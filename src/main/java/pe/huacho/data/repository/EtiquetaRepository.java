package pe.huacho.data.repository;

import java.util.List;

import pe.huacho.data.entity.Etiqueta;

public interface EtiquetaRepository {

	public List<Etiqueta> listar();
	public Etiqueta obtenerPorId(Integer id);
	public void guardar(Etiqueta objeto);
	public void desactivarPorId(Integer id);
	public List<Etiqueta> listarPorLugar(Integer id);
}
