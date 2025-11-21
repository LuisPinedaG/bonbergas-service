package pe.bonbergas.business;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.bonbergas.data.entity.TipoProducto;
import pe.bonbergas.data.entity.VProductos;
import pe.bonbergas.data.repository.ProductoRepository;

@Service
@Transactional
public class ProductoService {
	
	@Autowired
	private ProductoRepository productoRepository;
	
	 
	public List<VProductos> listarProductos() {
		return productoRepository.listarProductos();
	}
	
	public List<TipoProducto> listarTipoProductos() {
		return productoRepository.listarTipoProductos();
	}

}
