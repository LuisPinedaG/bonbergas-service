package pe.bonbergas.api;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor; 
import pe.bonbergas.business.ProveedorService;
import pe.bonbergas.business.dto.CompraCmd;
import pe.bonbergas.business.dto.EntregaVacioProveedorCmd;
import pe.bonbergas.business.dto.PagoProveedorCmd;
import pe.bonbergas.data.entity.Proveedor;

@RestController
@RequestMapping("/api/proveedor")
@RequiredArgsConstructor
@CrossOrigin
public class ProveedorResource {
	
	private final ProveedorService proveedorService;
	
    @GetMapping("listar")
    public ResponseEntity<?> cargarDatos() {
        return ApiResponse.execute(() -> proveedorService.listarProveedores());
    }
    
    @GetMapping("deuda/{proveedorId}")
    public ResponseEntity<?> listarDeudaPendientesPago(@PathVariable("proveedorId") Integer proveedorId) {
        return ApiResponse.execute(() -> proveedorService.listarDeudaPendientesPago(proveedorId));
    }
    
    @GetMapping("vaciosPedientes/{proveedorId}")
    public ResponseEntity<?> listarComprasPendientesVacios(@PathVariable("proveedorId") Integer proveedorId) {
        return ApiResponse.execute(() -> proveedorService.listarComprasPendientesVacios(proveedorId));
    }
    
	@PostMapping("guardar")
	public ResponseEntity<?> save(@RequestBody Proveedor dto) {
		return ApiResponse.execute(() -> {
			dto.setActivo(true);
			proveedorService.guardar(dto);
			return dto.getId();
		});
	}
	
    @PostMapping("registrarPagos")
    public ResponseEntity<?> registrarPagos(@RequestBody List<PagoProveedorCmd> pagos) {
    	proveedorService.registrarPagos(pagos);
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("registrarEntregasVacios")
    public ResponseEntity<?> registrarEntregasVacios(@RequestBody List<EntregaVacioProveedorCmd> entregaVacio) {
    	proveedorService.registrarEntregasVacios(entregaVacio);
        return ResponseEntity.ok().build();
    }
	
	@PostMapping("editar")
	public ResponseEntity<?> update(@RequestBody Proveedor dto) {
		return ApiResponse.execute(() -> { 
			proveedorService.actualizar(dto);
			return dto.getId();
		});
	}
	
	@DeleteMapping("{id},{estado}")
	public ResponseEntity<?> delete(@PathVariable("id") Integer id,@PathVariable("estado") Boolean estado) {
		return ApiResponse.execute(() -> {
			proveedorService.retirar(id,estado);
			return true;
		});
	}
	
}
