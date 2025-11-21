package pe.bonbergas.data.repository;

import java.util.List;

import pe.bonbergas.data.entity.TipoProducto;
import pe.bonbergas.data.entity.VProductos;

public interface ProductoRepository {

	List<VProductos> listarProductos();

	List<TipoProducto> listarTipoProductos();

}
