package pe.bonbergas.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import pe.bonbergas.business.CategoriaService;
import pe.bonbergas.data.entity.Categoria;

@RestController
@RequestMapping("/api/categoria")
@RequiredArgsConstructor
@CrossOrigin
public class CategoriaResource {

	private final CategoriaService service;
	
	@GetMapping
	public ResponseEntity<?> getAll() {
		return ApiResponse.execute(() -> service.listar());
	}

	@GetMapping("{id}")
	public ResponseEntity<?> get(@PathVariable("id") Integer id) {
		return ApiResponse.execute(() -> service.obtenerPorId(id));
	}

	@PostMapping
	public ResponseEntity<?> save(@RequestBody Categoria dto) {
		return ApiResponse.execute(() -> {
			dto.setActivo(true);
			service.guardar(dto);
			return dto.getId();
		});
	}
	
	@PutMapping
	public ResponseEntity<?> update(@RequestBody Categoria dto) {
		return ApiResponse.execute(() -> {
			service.actualizar(dto);
			return dto.getId();
		});
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> delete(@PathVariable("id") Integer id) {
		return ApiResponse.execute(() -> {
			service.retirar(id);
			return true;
		});
	}

}
