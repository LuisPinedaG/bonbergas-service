package pe.bonbergas.business;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.bonbergas.business.dto.EntregaVacioProveedorCmd;
import pe.bonbergas.business.dto.PagoProveedorCmd;
import pe.bonbergas.data.entity.Categoria;
import pe.bonbergas.data.entity.Proveedor;
import pe.bonbergas.data.entity.VDeudaProveedor;
import pe.bonbergas.data.entity.VPendienteVacioProveedor;
import pe.bonbergas.data.entity.VProveedores;
import pe.bonbergas.data.repository.ProveedorRepository;

@Service
@Transactional
public class ProveedorService {

	@Autowired
	private ProveedorRepository proveedorRepository;
	
	 
	public List<VProveedores> listarProveedores() {
		return proveedorRepository.listarProveedores();
	}
	
	public void guardar(Proveedor dto) { 
		proveedorRepository.guardar(dto);
	} 
	
	public void actualizar(Proveedor dto) {  
		proveedorRepository.actualizar(dto);
	}
	
	public void retirar(Integer id, Boolean estado) { 
		proveedorRepository.desactivarPorId(id,estado);
	}

	public List<VDeudaProveedor> listarDeudaPendientesPago(Integer proveedorId) {

		return proveedorRepository.listarDeudaPendientesPago(proveedorId);
	}

	public void registrarPagos(List<PagoProveedorCmd> pagos) {
		proveedorRepository.registrarPagos(pagos);
	}

	public List<VPendienteVacioProveedor>  listarComprasPendientesVacios(Integer proveedorId) {
		// TODO Auto-generated method stub
		return proveedorRepository.listarComprasPendientesVacios(proveedorId);
	}

	public void registrarEntregasVacios(List<EntregaVacioProveedorCmd> entregaVacio) {
		// TODO Auto-generated method stub
		proveedorRepository.registrarEntregasVacios(entregaVacio);
	}
}
