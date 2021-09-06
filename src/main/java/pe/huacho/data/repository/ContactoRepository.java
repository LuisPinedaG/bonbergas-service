package pe.huacho.data.repository;

import java.util.List;

import pe.huacho.data.entity.Contacto;
import pe.huacho.data.entity.VContacto;

public interface ContactoRepository {

	public List<Contacto> listar(Integer lugarId);
	public List<VContacto> listarVista(Integer lugarId);
	public Contacto obtenerPorId(Integer id);
	public void guardar(Contacto objeto);
	public void eliminarPorId(Integer id);
}
