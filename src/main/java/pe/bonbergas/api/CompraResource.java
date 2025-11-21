package pe.bonbergas.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import pe.bonbergas.business.CompraService;
import pe.bonbergas.business.dto.CompraCmd;  

@RestController
@RequestMapping("/api/compra")
@RequiredArgsConstructor
@CrossOrigin
public class CompraResource {
	
	private final CompraService compraService;
	
    @PostMapping("guardar")
    public ResponseEntity<?> crearCompra(@RequestBody CompraCmd compraCmd) {
        compraService.crearCompra(compraCmd);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("listar")
    public ResponseEntity<?> cargarDatos() {
        return ApiResponse.execute(() -> compraService.listarCompras());
    }
    

    @GetMapping("obtenerCompra/{compraId}")
    public ResponseEntity<?> obtenerCompraPorId(@PathVariable("compraId") Integer compraId) {

        return ApiResponse.execute(() -> compraService.obtenerCompraPorId(compraId));
    }
}
