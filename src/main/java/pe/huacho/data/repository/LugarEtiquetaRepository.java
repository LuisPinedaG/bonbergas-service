package pe.huacho.data.repository;

import pe.huacho.data.entity.LugarEtiqueta;

public interface LugarEtiquetaRepository {

	public void guardar(LugarEtiqueta objeto);
	public void eliminarPorId(Integer id);
}
