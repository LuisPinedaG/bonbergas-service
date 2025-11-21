package pe.bonbergas.business;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.bonbergas.data.entity.Categoria;
import pe.bonbergas.data.repository.CategoriaRepository;

@Service
@Transactional
public class CategoriaService {
	
	@Autowired
	private CategoriaRepository repository;
	
	public List<Categoria> listar() {
		return repository.listar();
	}
	
	public void guardar(Categoria dto) {
		validarPersistencia(dto);
		repository.guardar(dto);
	}
	
	private void validarPersistencia(Categoria objeto) {
		if (objeto == null) throw new RuntimeException("Categoria no puede ser nulo");
		if (objeto.getNombre() == null) throw new RuntimeException("Categoria.Nombre es obligatorio");
		if (objeto.getNombre().isBlank()) throw new RuntimeException("Categoria.Nombre es obligatorio");
		if (objeto.getDescripcion() == null) throw new RuntimeException("Categoria.Descripcion es obligatorio");
		if (objeto.getDescripcion().isBlank()) throw new RuntimeException("Categoria.Descripcion es obligatorio");
		if (objeto.getColor() == null) throw new RuntimeException("Categoria.Color es obligatorio");
		if (objeto.getColor().isBlank()) throw new RuntimeException("Categoria.Color es obligatorio");
		if (objeto.getOrden() == null) throw new RuntimeException("Categoria.Orden es obligatorio");
		if (objeto.getActivo() == null) throw new RuntimeException("Categoria.Activo es obligatorio");
	}
	
	private void validarId(Integer id) {
		if (id == null) throw new RuntimeException("Id es obligatorio");
		if (id <= 0) throw new RuntimeException("Id debe ser mayor o igual que cero");
	}
	
	public Categoria obtenerPorId(Integer id) {
		validarId(id);
		return repository.obtenerPorId(id);
	}
	
	public void actualizar(Categoria dto) {
		validarPersistencia(dto);
		var id = dto.getId();
		var objetoBd = obtenerPorId(id);
		if (objetoBd == null) throw new RuntimeException("No se encuentra el registro para su actualizacion");
		BeanUtils.copyProperties(dto, objetoBd);
		repository.guardar(objetoBd);
	}
	
	public void retirar(Integer id) {
		validarId(id);
		repository.desactivarPorId(id);
	}
}
