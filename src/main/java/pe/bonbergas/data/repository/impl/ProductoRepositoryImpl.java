package pe.bonbergas.data.repository.impl;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;

import pe.bonbergas.data.entity.Categoria;
import pe.bonbergas.data.entity.QCategoria;
import pe.bonbergas.data.entity.QTipoProducto;
import pe.bonbergas.data.entity.QVProductos;
import pe.bonbergas.data.entity.TipoProducto;
import pe.bonbergas.data.entity.VProductos;
import pe.bonbergas.data.repository.ProductoRepository;

@Repository
public class ProductoRepositoryImpl implements ProductoRepository{
	
	@PersistenceContext
	private EntityManager em;

	@Override
	public List<VProductos> listarProductos() {
		var q = new JPAQuery<VProductos>(em);
		var ee = QVProductos.vProductos;
		var cond = new BooleanBuilder();
		//cond.and(ee.activo.isTrue());
		var sql = q.from(ee).where(cond).orderBy(ee.id.asc());
		return sql.fetch();
	}

	@Override
	public List<TipoProducto> listarTipoProductos() {
		var q = new JPAQuery<TipoProducto>(em);
		var ee = QTipoProducto.tipoProducto;
		var cond = new BooleanBuilder();
		//cond.and(ee.activo.isTrue());
		var sql = q.from(ee).where(cond).orderBy(ee.id.asc());
		return sql.fetch();
	}
	
	
}
