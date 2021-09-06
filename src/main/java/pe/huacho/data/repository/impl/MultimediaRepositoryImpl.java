package pe.huacho.data.repository.impl;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPADeleteClause;
import com.querydsl.jpa.impl.JPAQuery;

import pe.huacho.data.entity.Multimedia;
import pe.huacho.data.entity.QMultimedia;
import pe.huacho.data.repository.MultimediaRepository;

@Repository
public class MultimediaRepositoryImpl implements MultimediaRepository {

	@PersistenceContext
	private EntityManager em;
	
	@Override
	public List<Multimedia> listar(String tabla, Integer tablaId) {
		var q = new JPAQuery<Multimedia>(em);
		var ee = QMultimedia.multimedia;
		var cond = new BooleanBuilder();
		cond.and(ee.tabla.eq(tabla));
		cond.and(ee.tablaId.eq(tablaId));
		var sql = q.from(ee).where(cond).orderBy(ee.descripcion.asc());
		return sql.fetch();
	}

	@Override
	public Multimedia obtenerPorId(Integer id) {
		return em.find(Multimedia.class, id);
	}

	@Override
	public void guardar(Multimedia objeto) {
		em.persist(objeto);
	}

	@Override
	public void eliminarPorId(Integer id) {
		var ee = QMultimedia.multimedia;
		var upd = new JPADeleteClause(em, ee);
		upd.where(ee.id.eq(id));
		upd.execute();
	}
}