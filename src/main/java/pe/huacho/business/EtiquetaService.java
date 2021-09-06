package pe.huacho.business;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.huacho.data.entity.Etiqueta;
import pe.huacho.data.entity.LugarEtiqueta;
import pe.huacho.data.repository.EtiquetaRepository;
import pe.huacho.data.repository.LugarEtiquetaRepository;

@Service
@Transactional
public class EtiquetaService {
	
	@Autowired
	private EtiquetaRepository repository;
	
	@Autowired
	private LugarEtiquetaRepository lugarEtiquetaRepository;
	
	public List<Etiqueta> listar() {
		return repository.listar();
	}
	
	public void guardar(Etiqueta dto) {
		validarPersistencia(dto);
		repository.guardar(dto);
	}
	
	private void validarPersistencia(Etiqueta objeto) {
		if (objeto == null) throw new RuntimeException("Etiqueta no puede ser nulo");
		
		if (objeto.getNombre() == null) throw new RuntimeException("Etiqueta.Nombre es obligatorio");
		if (objeto.getNombre().isBlank()) throw new RuntimeException("Etiqueta.Nombre es obligatorio");
		
		if (objeto.getColor() == null) throw new RuntimeException("Etiqueta.Color es obligatorio");
		if (objeto.getColor().isBlank()) throw new RuntimeException("Etiqueta.Color es obligatorio");
		
		if (objeto.getActivo() == null) throw new RuntimeException("Etiqueta.Activo es obligatorio");
	}
	
	private void validarId(Integer id) {
		if (id == null) throw new RuntimeException("Id es obligatorio");
		if (id <= 0) throw new RuntimeException("Id debe ser mayor o igual que cero");
	}
	
	public Etiqueta obtenerPorId(Integer id) {
		validarId(id);
		return repository.obtenerPorId(id);
	}
	
	public void actualizar(Etiqueta dto) {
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
	
	public Integer asociarLugar(Integer lugarId, Integer etiquetaId) {
		if (lugarId == null) throw new RuntimeException("LugarId es obligatorio");
		if (lugarId <= 0) throw new RuntimeException("LugarId debe ser mayor o igual que cero");
		
		if (etiquetaId == null) throw new RuntimeException("EtiquetaId es obligatorio");
		if (etiquetaId <= 0) throw new RuntimeException("EtiquetaId debe ser mayor o igual que cero");
		
		var lugarEtiqueta = new LugarEtiqueta();
		lugarEtiqueta.setEtiquetaId(etiquetaId);
		lugarEtiqueta.setLugarId(lugarId);
		
		lugarEtiquetaRepository.guardar(lugarEtiqueta);
		return lugarEtiqueta.getId();
	}
	
	public void desasociarLugar(Integer id) {
		validarId(id);
		lugarEtiquetaRepository.eliminarPorId(id);
	}
}
