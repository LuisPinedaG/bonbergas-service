package pe.huacho.business;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.huacho.business.dto.GuardarLugarDTO;
import pe.huacho.business.dto.LugarDTO;
import pe.huacho.data.entity.Lugar;
import pe.huacho.data.entity.VLugar;
import pe.huacho.data.repository.EtiquetaRepository;
import pe.huacho.data.repository.LugarEtiquetaRepository;
import pe.huacho.data.repository.LugarRepository;

@Service
@Transactional
public class LugarService {
	
	@Autowired
	private LugarRepository repository;
	
	@Autowired
	private ContactoService contactoService;
	
	@Autowired
	private EtiquetaRepository etiquetaRepository;
	
	@Autowired
	private MultimediaService multimediaService;
	
	@Autowired
	private LugarEtiquetaRepository lugarEtiquetaRepository;
	
	public List<VLugar> listar(Integer categoriaId) {
		return repository.listarVista(categoriaId);
	}
	
	public void guardarDTO(GuardarLugarDTO dto) {
		if (dto == null) throw new RuntimeException("GuardarLugarDTO no puede ser nulo");
		
		if (dto.getLugar() == null) throw new RuntimeException("GuardarLugarDTO.Lugar no puede ser nulo");
		if (dto.getListaContacto() == null) throw new RuntimeException("GuardarLugarDTO.ListaContacto no puede ser nulo");
		if (dto.getListaLugarEtiqueta() == null) throw new RuntimeException("GuardarLugarDTO.ListaLugarEtiqueta no puede ser nulo");
		if (dto.getListaMultimedia() == null) throw new RuntimeException("GuardarLugarDTO.ListaMultimedia no puede ser nulo");
		
		if (dto.getElimContactos() == null) throw new RuntimeException("GuardarLugarDTO.ElimContactos no puede ser nulo");
		if (dto.getElimLugarEtiqueta() == null) throw new RuntimeException("GuardarLugarDTO.ElimLugarEtiqueta no puede ser nulo");
		if (dto.getElimMultimedia() == null) throw new RuntimeException("GuardarLugarDTO.ElimMultimedia no puede ser nulo");
		
		var lugar = dto.getLugar();
		if(lugar.getId() == null)
			guardar(lugar);
		else
			actualizar(lugar);
		
		var etiquetasAsignadas = dto.getListaLugarEtiqueta();
		etiquetasAsignadas.forEach(le -> {
			if (le.getId() == null) {
				lugarEtiquetaRepository.guardar(le);
			}
		});
		var contactos = dto.getListaContacto();
		contactos.forEach(co -> {
			if (co.getId() == null) 
				contactoService.guardar(co);
			else 
				contactoService.actualizar(co);
		});
		var multimedias = dto.getListaMultimedia();
		multimedias.forEach(mu -> {
			if (mu.getId() == null)
				multimediaService.guardar(mu);
			else
				multimediaService.actualizar(mu);
		});
		
		dto.getElimContactos().forEach(id -> contactoService.retirar(id));
		dto.getElimMultimedia().forEach(id -> multimediaService.retirar(id));
		dto.getElimLugarEtiqueta().forEach(id -> lugarEtiquetaRepository.eliminarPorId(id));
		
	}
	
	public void guardar(Lugar dto) {
		validarPersistencia(dto);
		repository.guardar(dto);
	}
	
	private void validarPersistencia(Lugar objeto) {
		if (objeto == null) throw new RuntimeException("Lugar no puede ser nulo");
		
		if (objeto.getNombre() == null) throw new RuntimeException("Lugar.Nombre es obligatorio");
		if (objeto.getNombre().isBlank()) throw new RuntimeException("Lugar.Nombre es obligatorio");
		
		if (objeto.getDescripcion() == null) throw new RuntimeException("Lugar.Descripcion es obligatorio");
		if (objeto.getDescripcion().isBlank()) throw new RuntimeException("Lugar.Descripcion es obligatorio");
		
		if (objeto.getCategoriaId() == null) throw new RuntimeException("Lugar.CategoriaId es obligatorio");
		if (objeto.getCategoriaId() <= 0) throw new RuntimeException("Lugar.CategoriaId debe ser mayor o igual que cero");
		
		if (objeto.getLatitud() == null) throw new RuntimeException("Lugar.Latitud es obligatorio");
		if (objeto.getLatitud().isBlank()) throw new RuntimeException("Lugar.Latitud es obligatorio");
		
		if (objeto.getLongitud() == null) throw new RuntimeException("Lugar.Longitud es obligatorio");
		if (objeto.getLongitud().isBlank()) throw new RuntimeException("Lugar.Longitud es obligatorio");
		
		if (objeto.getOrden() == null) throw new RuntimeException("Lugar.Orden es obligatorio");
		if (objeto.getActivo() == null) throw new RuntimeException("Lugar.Activo es obligatorio");
	}
	
	private void validarId(Integer id) {
		if (id == null) throw new RuntimeException("Id es obligatorio");
		if (id <= 0) throw new RuntimeException("Id debe ser mayor o igual que cero");
	}
	
	public Lugar obtenerPorId(Integer id) {
		validarId(id);
		return repository.obtenerPorId(id);
	}
	
	public LugarDTO obtenerDTOPorId(Integer id) {
		validarId(id);
		var dto = new LugarDTO();
		var lugar = repository.obtenerPorId(id);
		var contactos = contactoService.listarVista(id);
		var multimedias = multimediaService.listar("Lugar", id);
		var etiquetas = etiquetaRepository.listarPorLugar(id); 
		dto.setLugar(lugar);
		dto.setContactos(contactos);
		dto.setEtiquetas(etiquetas);
		dto.setMultimedias(multimedias);
		return dto;
	}
	
	public void actualizar(Lugar dto) {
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
