package pe.bonbergas.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 

import lombok.RequiredArgsConstructor;
import pe.bonbergas.business.ProductoService;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
@CrossOrigin
public class ProductoResource {

	private final ProductoService productoService;
	
    @GetMapping("listarProductos")
    public ResponseEntity<?> listarProductos() {
        return ApiResponse.execute(() -> productoService.listarProductos());
    }
    
    @GetMapping("listarTipoProductos")
    public ResponseEntity<?> listarTipoProductos() {
        return ApiResponse.execute(() -> productoService.listarTipoProductos());
    }
    
}
