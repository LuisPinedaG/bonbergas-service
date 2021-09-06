package pe.huacho.data.repository;

import java.util.List;

import pe.huacho.data.entity.Usuario;

public interface UsuarioRepository {

	Usuario obtenerUsuarioPorLlave(String llave);

	void guardar(Usuario usuario);

	List<Usuario> listarUsuarios();

	void eliminar(String llave);

	Usuario iniciarSesion(String clave, String llave);

}
