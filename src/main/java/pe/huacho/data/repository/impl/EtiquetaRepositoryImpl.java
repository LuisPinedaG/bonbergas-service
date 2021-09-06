package pe.huacho.data.repository.impl;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAUpdateClause;

import pe.huacho.data.entity.Etiqueta;
import pe.huacho.data.entity.QEtiqueta;
import pe.huacho.data.entity.QLugarEtiqueta;
import pe.huacho.data.repository.EtiquetaRepository;

@Repository
public class EtiquetaRepositoryImpl implements EtiquetaRepository {

	@PersistenceContext
	private EntityManager em;
	
	@Override
	public List<Etiqueta> listar() {
		var q = new JPAQuery<Etiqueta>(em);
		var ee = QEtiqueta.etiqueta;
		var cond = new BooleanBuilder();
		cond.and(ee.activo.isTrue());
		var sql = q.from(ee).where(cond).orderBy(ee.nombre.asc());
		return sql.fetch();
	}

	@Override
	public Etiqueta obtenerPorId(Integer id) {
		return em.find(Etiqueta.class, id);
	}

	@Override
	public void guardar(Etiqueta objeto) {
		em.persist(objeto);
	}

	@Override
	public void desactivarPorId(Integer id) {
		var ee = QEtiqueta.etiqueta;
		var upd = new JPAUpdateClause(em, ee);
		upd.set(ee.activo, false);
		upd.where(ee.id.eq(id));
		upd.execute();
	}

	@Override
	public List<Etiqueta> listarPorLugar(Integer id) {
		var q = new JPAQuery<Etiqueta>(em);
		var ee = QEtiqueta.etiqueta;
		var le = QLugarEtiqueta.lugarEtiqueta;
		var cond = new BooleanBuilder();
		cond.and(ee.activo.isTrue());
		var sql = q.from(ee).join(le).on(le.lugarId.eq(ee.id)).where(cond).orderBy(ee.nombre.asc());
		return sql.fetch();
	}
}