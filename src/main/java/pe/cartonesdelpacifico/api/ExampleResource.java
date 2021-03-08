package pe.cartonesdelpacifico.api;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cartopac.util.api.ApiResponse;
import com.cartopac.util.autorizacion.Autorizacion;

import lombok.RequiredArgsConstructor;
import pe.cartonesdelpacifico.business.ExampleService;
import pe.cartonesdelpacifico.business.dto.ExampleCmd;

@RestController
@RequestMapping("/api/example")
@RequiredArgsConstructor
@CrossOrigin
public class ExampleResource {

	private final ExampleService exampleService;

	@GetMapping("path/{param}")
	public ResponseEntity<?> conParametro(@PathVariable("param") Integer param) {
		return ApiResponse.execute(() -> exampleService.listar(param));
	}

	@PostMapping
	public ResponseEntity<?> post(@RequestBody ExampleCmd dto, HttpServletRequest req) {
		return ApiResponse.execute(() -> exampleService.metodoTransaccional(dto, new Autorizacion(req)));
	}

}
