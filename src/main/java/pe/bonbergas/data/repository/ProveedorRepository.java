package pe.bonbergas.data.repository;

import java.util.List;

import pe.bonbergas.business.dto.EntregaVacioProveedorCmd;
import pe.bonbergas.business.dto.PagoProveedorCmd;
import pe.bonbergas.data.entity.Proveedor;
import pe.bonbergas.data.entity.VDeudaProveedor;
import pe.bonbergas.data.entity.VPendienteVacioProveedor;
import pe.bonbergas.data.entity.VProveedores;

public interface ProveedorRepository {

	List<VProveedores> listarProveedores();

	void guardar(Proveedor dto);

	void actualizar(Proveedor dto);

	void desactivarPorId(Integer id, Boolean estado);

	List<VDeudaProveedor> listarDeudaPendientesPago(Integer proveedorId);

	void registrarPagos(List<PagoProveedorCmd> pagos);

	List<VPendienteVacioProveedor> listarComprasPendientesVacios(Integer proveedorId);

	void registrarEntregasVacios(List<EntregaVacioProveedorCmd> entregaVacio);

}
