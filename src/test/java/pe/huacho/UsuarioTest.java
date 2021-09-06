package pe.huacho;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.stream.Collectors;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import pe.huacho.business.UsuarioService;
import pe.huacho.data.entity.Usuario;

@SpringBootTest
public class UsuarioTest {

	@Autowired
	private UsuarioService usuarioService;
	
	@Test
	@Order(1)
	public void registrar() {
		var usuario = new Usuario();
		usuario.setLlave("manager");
		usuario.setClave("abc123");
		usuario.setNombres("Manager");
		usuario.setActivo(true);
		
		try {
			usuarioService.registrar(usuario);
			var usuarios = usuarioService.listarUsuarios();
			var existente = usuarios.stream().filter(us -> us.getLlave().equals(usuario.getLlave())).collect(Collectors.toList());
			assertTrue(existente.size() > 0, "No se ha registrado el usuario correctamente");
		} catch (Exception ex) {
			assertTrue(ex.getMessage().equals("Usuario.Llave ya existe en la base de datos"), "Mensaje incorrecto");
		}
	}
	
	@Test
	@Order(2)
	public void actualizar() {
		var usuario = new Usuario();
		usuario.setLlave("manager");
		usuario.setClave("manager123");
		usuario.setNombres("Manager Upd");
		usuario.setActivo(true);
		
		usuarioService.actualizar(usuario);
		var usuarioBd = usuarioService.obtenerUsuarioPorLlave(usuario.getLlave());
		
		assertTrue(usuarioBd != null, "No se encontró el usuario");
		assertTrue(usuarioBd.getNombres().equals(usuario.getNombres()), "No son iguales luego de actualizar");
	}
	
	@Test
	@Order(3)
	public void iniciarSesion() {
		var llave = "manager";
		var clave = "manager123";
		var usuarioLogeado = usuarioService.iniciarSesion(llave, clave);
		assertTrue(usuarioLogeado != null, "No se encontró el usuario en BD !!");
	}
}
