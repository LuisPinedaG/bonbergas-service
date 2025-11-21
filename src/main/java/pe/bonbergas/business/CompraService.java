package pe.bonbergas.business;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;

import pe.bonbergas.business.dto.CompraCmd;
import pe.bonbergas.data.entity.VComprasResumen;
import pe.bonbergas.data.entity.VProductos;
import pe.bonbergas.data.repository.CompraRepository; 

@Service
@Transactional
public class CompraService {

	@Autowired
	private CompraRepository compraRepository;   

    public void crearCompra(CompraCmd compraCmd) {
	        try { 
	            compraRepository.crearCompra(compraCmd);
	        } catch (Exception e) {
	            throw new RuntimeException("Error al crear la compra", e);
	        }
    }
 
	
	public List<VComprasResumen> listarCompras() {
		return compraRepository.listarCompras();
	}


	public CompraCmd obtenerCompraPorId(Integer compraId) {
		return compraRepository.obtenerCompraPorId(compraId);
	}
	

 
	
}
