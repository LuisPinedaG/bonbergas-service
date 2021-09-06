package pe.huacho.data.repository;

import java.util.List;

import pe.huacho.data.entity.Multimedia;

public interface MultimediaRepository {

	public List<Multimedia> listar(String tabla, Integer tablaId);
	public Multimedia obtenerPorId(Integer id);
	public void guardar(Multimedia objeto);
	public void eliminarPorId(Integer id);
}
