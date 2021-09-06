package pe.huacho.business;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.huacho.data.entity.Contacto;
import pe.huacho.data.entity.VContacto;
import pe.huacho.data.repository.ContactoRepository;

@Service
@Transactional
public class ContactoService {
	
	@Autowired
	private ContactoRepository repository;
	
	public List<VContacto> listar(Integer lugarId) {
		return repository.listarVista(lugarId);
	}
	
	public void guardar(Contacto dto) {
		validarPersistencia(dto);
		repository.guardar(dto);
	}
	
	private void validarPersistencia(Contacto objeto) {
		if (objeto == null) throw new RuntimeException("Contacto no puede ser nulo");
		
		if (objeto.getValorVisible() == null) throw new RuntimeException("Contacto.ValorVisible es obligatorio");
		if (objeto.getValorVisible().isBlank()) throw new RuntimeException("Contacto.ValorVisible es obligatorio");
		
		if (objeto.getLugarId() == null) throw new RuntimeException("Contacto.LugarId es obligatorio");
		if (objeto.getLugarId() <= 0) throw new RuntimeException("Contacto.LugarId debe ser mayor o igual que cero");
		
		if (objeto.getTipoContactoId() == null) throw new RuntimeException("Contacto.TipoContactoId es obligatorio");
		if (objeto.getTipoContactoId() <= 0) throw new RuntimeException("Contacto.TipoContactoId debe ser mayor o igual que cero");
	}
	
	private void validarId(Integer id) {
		if (id == null) throw new RuntimeException("Id es obligatorio");
		if (id <= 0) throw new RuntimeException("Id debe ser mayor o igual que cero");
	}
	
	public Contacto obtenerPorId(Integer id) {
		validarId(id);
		return repository.obtenerPorId(id);
	}
	
	public void actualizar(Contacto dto) {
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

	public List<VContacto> listarVista(Integer id) {
		return repository.listarVista(id);
	}
}
