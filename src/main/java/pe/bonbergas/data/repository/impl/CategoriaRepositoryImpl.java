package pe.bonbergas.data.repository.impl;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAUpdateClause;

import pe.bonbergas.data.entity.Categoria;
import pe.bonbergas.data.entity.QCategoria;
import pe.bonbergas.data.repository.CategoriaRepository;

@Repository
public class CategoriaRepositoryImpl implements CategoriaRepository {

	@PersistenceContext
	private EntityManager em;
	
	@Override
	public List<Categoria> listar() {
		var q = new JPAQuery<Categoria>(em);
		var ee = QCategoria.categoria;
		var cond = new BooleanBuilder();
		cond.and(ee.activo.isTrue());
		var sql = q.from(ee).where(cond).orderBy(ee.orden.asc());
		return sql.fetch();
	}

	@Override
	public Categoria obtenerPorId(Integer id) {
		return em.find(Categoria.class, id);
	}

	@Override
	public void guardar(Categoria objeto) {
		em.persist(objeto);
	}

	@Override
	public void desactivarPorId(Integer id) {
		var ee = QCategoria.categoria;
		var upd = new JPAUpdateClause(em, ee);
		upd.set(ee.activo, false);
		upd.where(ee.id.eq(id));
		upd.execute();
	}
}