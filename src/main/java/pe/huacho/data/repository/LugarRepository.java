package pe.huacho.data.repository;

import java.util.List;

import pe.huacho.data.entity.Lugar;
import pe.huacho.data.entity.VLugar;

public interface LugarRepository {

	public List<Lugar> listar(Integer categoriaId);
	public List<VLugar> listarVista(Integer categoriaId);
	public Lugar obtenerPorId(Integer id);
	public void guardar(Lugar objeto);
	public void desactivarPorId(Integer id);
}
