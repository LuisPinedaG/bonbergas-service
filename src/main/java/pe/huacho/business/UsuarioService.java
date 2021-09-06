package pe.huacho.business;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.huacho.data.entity.Usuario;
import pe.huacho.data.repository.UsuarioRepository;

@Service
@Transactional
public class UsuarioService {
	
	@Autowired
	private UsuarioRepository usuarioRepository;

	public void registrar(Usuario usuario) {
		if (usuario == null) throw new RuntimeException("Usuario no puede ser nulo");
		if (usuario.getClave() == null) throw new RuntimeException("Usuario.Clave es obligatorio");
		if (usuario.getClave().isBlank()) throw new RuntimeException("Usuario.Clave es obligatorio");
		if (usuario.getLlave() == null) throw new RuntimeException("Usuario.Llave es obligatorio");
		if (usuario.getLlave().isBlank()) throw new RuntimeException("Usuario.Llave es obligatorio");
		if (usuario.getNombres() == null) throw new RuntimeException("Usuario.Nombres es obligatorio");
		if (usuario.getNombres().isBlank()) throw new RuntimeException("Usuario.Nombres es obligatorio");
		
		usuario.setActivo(true);
		
		var usuarioExistente = usuarioRepository.obtenerUsuarioPorLlave(usuario.getLlave());
		if (usuarioExistente != null) throw new RuntimeException("Usuario.Llave ya existe en la base de datos");
		usuarioRepository.guardar(usuario);
	}

	public List<Usuario> listar() {
		return usuarioRepository.listarUsuarios();
	}

	public void eliminar(String llave) {
		if (llave == null) throw new RuntimeException("Llave es obligatoria para eliminar");
		if (llave.isEmpty()) throw new RuntimeException("Llave es obligatoria para eliminar");
		
		usuarioRepository.eliminar(llave);
	}

	public Usuario obtenerUsuarioPorLlave(String llave) {
		if (llave == null) throw new RuntimeException("Llave es obligatoria");
		if (llave.isEmpty()) throw new RuntimeException("Llave es obligatoria");
		return usuarioRepository.obtenerUsuarioPorLlave(llave);
	}

	public void actualizar(Usuario usuario) {
		if (usuario == null) throw new RuntimeException("Usuario no puede ser nulo");
		if (usuario.getClave() == null) throw new RuntimeException("Usuario.Clave es obligatorio");
		if (usuario.getClave().isBlank()) throw new RuntimeException("Usuario.Clave es obligatorio");
		if (usuario.getLlave() == null) throw new RuntimeException("Usuario.Llave es obligatorio");
		if (usuario.getLlave().isBlank()) throw new RuntimeException("Usuario.Llave es obligatorio");
		if (usuario.getNombres() == null) throw new RuntimeException("Usuario.Nombres es obligatorio");
		if (usuario.getNombres().isBlank()) throw new RuntimeException("Usuario.Nombres es obligatorio");
		var llave = usuario.getLlave();
		var usuarioBd = obtenerUsuarioPorLlave(llave);
		if (usuarioBd == null) throw new RuntimeException("No se encuentra el registro para su actualizacion");
		BeanUtils.copyProperties(usuario, usuarioBd);
		usuarioRepository.guardar(usuarioBd);
	}

	public Usuario iniciarSesion(String llave, String clave) {
		if (clave == null) throw new RuntimeException("Clave es obligatorio");
		if (clave.isBlank()) throw new RuntimeException("Clave es obligatorio");
		if (llave == null) throw new RuntimeException("Llave es obligatorio");
		if (llave.isBlank()) throw new RuntimeException("Llave es obligatorio");
		var us = usuarioRepository.iniciarSesion(clave, llave);
		if (us == null) {
			throw new RuntimeException("Usuario o clave inválido");
		}
		if (!us.getActivo()) {
			throw new RuntimeException("Usuario se encuentra inactivo");
		}
		us.setClave("******");
		return us;
	}

}
