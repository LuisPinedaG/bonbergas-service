package pe.huacho.data.repository;

import java.util.List;

import pe.huacho.data.entity.Categoria;

public interface CategoriaRepository {

	public List<Categoria> listar();
	public Categoria obtenerPorId(Integer id);
	public void guardar(Categoria objeto);
	public void desactivarPorId(Integer id);
}
