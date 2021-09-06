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
import pe.huacho.business.UsuarioService;
import pe.huacho.business.dto.LoginDTO;
import pe.huacho.data.entity.Usuario;

@RestController
@RequestMapping("/api/usuario")
@RequiredArgsConstructor
@CrossOrigin
public class UsuarioResource {

	private final UsuarioService service;
	
	@GetMapping
	public ResponseEntity<?> getAll() {
		return ApiResponse.execute(() -> service.listar());
	}

	@GetMapping("{id}")
	public ResponseEntity<?> get(@PathVariable("id") String id) {
		return ApiResponse.execute(() -> service.obtenerUsuarioPorLlave(id));
	}
	
	@PostMapping
	public ResponseEntity<?> login(@RequestBody LoginDTO dto) {
		return ApiResponse.execute(() -> {
			var us = service.iniciarSesion(dto.getLlave(), dto.getLlave());
			return us;
		});
	}

	@PostMapping
	public ResponseEntity<?> save(@RequestBody Usuario dto) {
		return ApiResponse.execute(() -> {
			dto.setActivo(true);
			service.registrar(dto);
			return dto.getLlave();
		});
	}
	
	@PutMapping
	public ResponseEntity<?> update(@RequestBody Usuario dto) {
		return ApiResponse.execute(() -> {
			service.actualizar(dto);
			return dto.getLlave();
		});
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> delete(@PathVariable("id") String id) {
		return ApiResponse.execute(() -> {
			service.eliminar(id);
			return true;
		});
	}

}
