package pe.huacho.business;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.huacho.data.entity.Multimedia;
import pe.huacho.data.repository.MultimediaRepository;

@Service
@Transactional
public class MultimediaService {
	
	@Autowired
	private MultimediaRepository repository;
	
	public List<Multimedia> listar(String tabla, Integer tablaId) {
		return repository.listar(tabla, tablaId);
	}
	
	public void guardar(Multimedia dto) {
		validarPersistencia(dto);
		repository.guardar(dto);
	}
	
	private void validarPersistencia(Multimedia objeto) {
		if (objeto == null) throw new RuntimeException("Multimedia no puede ser nulo");
		if (objeto.getTabla() == null) throw new RuntimeException("Multimedia.Tabla es obligatorio");
		if (objeto.getTabla().isBlank()) throw new RuntimeException("Multimedia.Tabla es obligatorio");
		if (objeto.getTablaId() == null) throw new RuntimeException("Multimedia.TablaId es obligatorio");
		if (objeto.getTablaId() <= 0) throw new RuntimeException("Multimedia.TablaId debe ser mayor o igual que cero");
		if (objeto.getMedia() == null) throw new RuntimeException("Multimedia.Media es obligatorio");
		if (objeto.getNombreArchivo() == null) throw new RuntimeException("Multimedia.NombreArchivo es obligatorio");
		if (objeto.getNombreArchivo().isBlank()) throw new RuntimeException("Multimedia.NombreArchivo es obligatorio");
		if (objeto.getContentType() == null) throw new RuntimeException("Multimedia.ContentType es obligatorio");
		if (objeto.getContentType().isBlank()) throw new RuntimeException("Multimedia.ContentType es obligatorio");
	}
	
	private void validarId(Integer id) {
		if (id == null) throw new RuntimeException("Id es obligatorio");
		if (id <= 0) throw new RuntimeException("Id debe ser mayor o igual que cero");
	}
	
	public Multimedia obtenerPorId(Integer id) {
		validarId(id);
		return repository.obtenerPorId(id);
	}
	
	public void actualizar(Multimedia dto) {
		validarPersistencia(dto);
		var id = dto.getId();
		var objetoBd = obtenerPorId(id);
		if (objetoBd == null) throw new RuntimeException("No se encuentra el registro para su actualizacion");
		BeanUtils.copyProperties(dto, objetoBd);
		repository.guardar(objetoBd);
	}
	
	public void retirar(Integer id) {
		validarId(id);
		repository.eliminarPorId(id);
	}
}
