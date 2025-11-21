package pe.bonbergas.data.repository.impl;

import java.sql.Types;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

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

import pe.bonbergas.business.dto.CompraCmd;
import pe.bonbergas.business.dto.CompraDetalleCmd;
import pe.bonbergas.data.entity.QVComprasResumen;
import pe.bonbergas.data.entity.QVProductos;
import pe.bonbergas.data.entity.VComprasResumen;
import pe.bonbergas.data.entity.VProductos;
import pe.bonbergas.data.repository.CompraRepository;

@Repository
public class CompraRepositoryImpl implements CompraRepository{

	@PersistenceContext
	private EntityManager em; 
	
	@Autowired
    private ObjectMapper objectMapper;
    
    @Autowired
	private JdbcTemplate jdbcTemplate;
	
	 
	
	@Override
	public void crearCompra(CompraCmd compraCmd) {
	    try {
	        String detalleJson = objectMapper.writeValueAsString(compraCmd.getDetalles());
	    	var call = new SimpleJdbcCall(jdbcTemplate).withProcedureName("SP_RegistrarCompra")
					.withSchemaName("dbo"); 

 
	        call.addDeclaredParameter(new SqlParameter("Serie", Types.VARCHAR));
	        call.addDeclaredParameter(new SqlParameter("Correlativo", Types.VARCHAR));
	        call.addDeclaredParameter(new SqlParameter("ProveedorId", Types.INTEGER));
	        call.addDeclaredParameter(new SqlParameter("EstadoId", Types.INTEGER));
	        call.addDeclaredParameter(new SqlParameter("PagoInicial", Types.FLOAT));
	        call.addDeclaredParameter(new SqlParameter("MontoTotal", Types.FLOAT));
	        call.addDeclaredParameter(new SqlParameter("Observaciones", Types.VARCHAR));
	        call.addDeclaredParameter(new SqlParameter("DetalleJson", Types.VARCHAR)); // O NVARCHAR(MAX)

	        Map<String, Object> params = new HashMap<>();
	        params.put("Serie", compraCmd.getSerie());
	        params.put("Correlativo", compraCmd.getCorrelativo());
	        params.put("ProveedorId", compraCmd.getProveedorId());
	        params.put("EstadoId", compraCmd.getEstadoId());
	        params.put("PagoInicial", compraCmd.getPagoInicial());
	        params.put("MontoTotal", compraCmd.getMontoTotal());
	        params.put("Observaciones", compraCmd.getObservaciones());
	        params.put("DetalleJson", detalleJson);

	        call.execute(params);

	    } catch (Exception e) {
	        throw new RuntimeException("Error al convertir detalle a JSON", e);
	    }
	}



	@Override
	public List<VComprasResumen> listarCompras() {
		var q = new JPAQuery<VComprasResumen>(em);
		var ee = QVComprasResumen.vComprasResumen;
		var cond = new BooleanBuilder();
		//cond.and(ee.activo.isTrue());
		var sql = q.from(ee).where(cond).orderBy(ee.id.asc());
		return sql.fetch();
	}



	@Override
	public CompraCmd obtenerCompraPorId(Integer compraId) {
		var call = new SimpleJdbcCall(jdbcTemplate).withProcedureName("spObtenerCompraPorId")
				.withSchemaName("dbo");

		call.addDeclaredParameter(new SqlParameter("compraId", Types.INTEGER));
		var result = call.execute(compraId);

		var compraCabecera = ((List<?>) result.get("#result-set-1")).stream().map(e -> {
			return objectMapper.convertValue(e, CompraCmd.class);
		}).findFirst().orElse(null);

		if (Objects.nonNull(compraCabecera)) {

			var compraDetalle = ((List<?>) result.get("#result-set-2")).stream().map(e -> {
				return objectMapper.convertValue(e, CompraDetalleCmd.class);
			}).collect(Collectors.toList());

			 
			compraCabecera.setDetalles(compraDetalle); 
		}

		return compraCabecera;
	}
}
