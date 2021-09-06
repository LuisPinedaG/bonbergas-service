package pe.huacho.api;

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
import pe.huacho.api.filtro.LugarFiltro;
import pe.huacho.business.LugarService;
import pe.huacho.business.dto.GuardarLugarDTO;

@RestController
@RequestMapping("/api/lugar")
@RequiredArgsConstructor
@CrossOrigin
public class LugarResource {

	private final LugarService service;
	
	@GetMapping
	public ResponseEntity<?> getAll(LugarFiltro filtro) {
		return ApiResponse.execute(() -> service.listar(filtro == null ? null : filtro.getCategoriaId()));
	}

	@GetMapping("{id}")
	public ResponseEntity<?> get(@PathVariable("id") Integer id) {
		return ApiResponse.execute(() -> service.obtenerDTOPorId(id));
	}

	@PostMapping
	public ResponseEntity<?> save(@RequestBody GuardarLugarDTO dto) {
		return ApiResponse.execute(() -> {
			service.guardarDTO(dto);
			return dto.getLugar().getId();
		});
	}
	
	@PutMapping
	public ResponseEntity<?> update(@RequestBody GuardarLugarDTO dto) {
		return ApiResponse.execute(() -> {
			service.guardarDTO(dto);
			return dto.getLugar().getId();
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
