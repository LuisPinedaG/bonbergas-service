package pe.bonbergas.data.repository;

import java.util.List;

import pe.bonbergas.business.dto.CompraCmd;
import pe.bonbergas.data.entity.VComprasResumen;

public interface CompraRepository {

	void crearCompra(CompraCmd compraCmd);

	List<VComprasResumen> listarCompras();

	CompraCmd obtenerCompraPorId(Integer compraId);

}
