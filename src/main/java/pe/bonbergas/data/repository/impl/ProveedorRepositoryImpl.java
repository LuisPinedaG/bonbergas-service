package pe.bonbergas.data.repository.impl;

import java.sql.Types;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAUpdateClause;

import pe.bonbergas.business.dto.EntregaVacioProveedorCmd;
import pe.bonbergas.business.dto.PagoProveedorCmd;
import pe.bonbergas.data.entity.Proveedor;
import pe.bonbergas.data.entity.QProveedor;
import pe.bonbergas.data.entity.QVDeudaProveedor;
import pe.bonbergas.data.entity.QVPendienteVacioProveedor;
import pe.bonbergas.data.entity.QVProveedores;
import pe.bonbergas.data.entity.VDeudaProveedor;
import pe.bonbergas.data.entity.VPendienteVacioProveedor;
import pe.bonbergas.data.entity.VProveedores;
import pe.bonbergas.data.repository.ProveedorRepository; 

@Repository
public class ProveedorRepositoryImpl implements ProveedorRepository {
	
	@PersistenceContext
	private EntityManager em;
	
	@Autowired
    private ObjectMapper objectMapper;
    
    @Autowired
	private JdbcTemplate jdbcTemplate;
    
    
	@Override
	public List<VProveedores> listarProveedores() {
		var q = new JPAQuery<VProveedores>(em);
		var ee = QVProveedores.vProveedores;
		var cond = new BooleanBuilder();
		//cond.and(ee.activo.isTrue());
		var sql = q.from(ee).where(cond).orderBy(ee.id.asc());
		return sql.fetch();
	}

	@Override
	public List<VDeudaProveedor> listarDeudaPendientesPago(Integer proveedorId) {
		var q = new JPAQuery<VDeudaProveedor>(em);
		var ee = QVDeudaProveedor.vDeudaProveedor;
		var cond = new BooleanBuilder();
		cond.and(ee.proveedorId.eq(proveedorId));
		var sql = q.from(ee).where(cond).orderBy(ee.fechaRegistro.asc());
		return sql.fetch();
	}
		
	
	@Override
	public void guardar(Proveedor dto) {
		em.persist(dto); 
	}

	@Override
	public void actualizar(Proveedor dto) {
		// TABLA DE PREPRENSA_Clisse 
		var p = QProveedor.proveedor;
		new JPAUpdateClause(em, p)
		.set(p.ruc, dto.getRuc()) 
		.set(p.nombre, dto.getNombre())
		.set(p.direccion, dto.getDireccion())
		.set(p.telefono,dto.getTelefono())  
		.where(p.id.eq(dto.getId())).execute();  
	}

	@Override
	public void desactivarPorId(Integer id, Boolean estado) {
		var p = QProveedor.proveedor;
		new JPAUpdateClause(em, p)
		.set(p.activo, estado)    
		.where(p.id.eq(id)).execute();  
		
	}

	@Override
	public void registrarPagos(List<PagoProveedorCmd> pagos) {
	    try {
	        String detalleJson = objectMapper.writeValueAsString(pagos);
	        
	    	var call = new SimpleJdbcCall(jdbcTemplate).withProcedureName("SP_RegistrarPagoProveedor")
					.withSchemaName("dbo"); 
 
	        call.addDeclaredParameter(new SqlParameter("DetalleJson", Types.VARCHAR)); // O NVARCHAR(MAX)

	        Map<String, Object> params = new HashMap<>(); 
	        params.put("DetalleJson", detalleJson);

	        call.execute(params);

	    } catch (Exception e) {
	        throw new RuntimeException("Error al convertir detalle a JSON", e);
	    }
	}

	@Override
	public List<VPendienteVacioProveedor> listarComprasPendientesVacios(Integer proveedorId) {
		var q = new JPAQuery<VPendienteVacioProveedor>(em);
		var ee = QVPendienteVacioProveedor.vPendienteVacioProveedor;
		var cond = new BooleanBuilder();
		cond.and(ee.proveedorId.eq(proveedorId));
		var sql = q.from(ee).where(cond).orderBy(ee.fechaRegistro.asc());
		return sql.fetch();
	}

	@Override
	public void registrarEntregasVacios(List<EntregaVacioProveedorCmd> entregaVacio) {
	    
		try {
	        String detalleJson = objectMapper.writeValueAsString(entregaVacio);
	        
	    	var call = new SimpleJdbcCall(jdbcTemplate).withProcedureName("SP_RegistrarEntregaVacioProveedor")
					.withSchemaName("dbo"); 
 
	        call.addDeclaredParameter(new SqlParameter("DetalleJson", Types.VARCHAR)); // O NVARCHAR(MAX)

	        Map<String, Object> params = new HashMap<>(); 
	        params.put("DetalleJson", detalleJson);

	        call.execute(params);

	    } catch (Exception e) {
	        throw new RuntimeException("Error al convertir detalle a JSON", e);
	    }
		
		
	}


}
