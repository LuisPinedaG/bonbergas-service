package pe.huacho.data.repository.impl;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAUpdateClause;

import pe.huacho.data.entity.Lugar;
import pe.huacho.data.entity.QLugar;
import pe.huacho.data.entity.QVLugar;
import pe.huacho.data.entity.VLugar;
import pe.huacho.data.repository.LugarRepository;

@Repository
public class LugarRepositoryImpl implements LugarRepository {

	@PersistenceContext
	private EntityManager em;
	
	@Override
	public List<Lugar> listar(Integer categoriaId) {
		var q = new JPAQuery<Lugar>(em);
		var ee = QLugar.lugar;
		var cond = new BooleanBuilder();
		cond.and(ee.activo.isTrue());
		if (categoriaId != null)
			cond.and(ee.categoriaId.eq(categoriaId));
		var sql = q.from(ee).where(cond).orderBy(ee.orden.asc());
		return sql.fetch();
	}
	
	@Override
	public List<VLugar> listarVista(Integer categoriaId) {
		var q = new JPAQuery<VLugar>(em);
		var ee = QVLugar.vLugar;
		var cond = new BooleanBuilder();
		cond.and(ee.activo.isTrue());
		if (categoriaId != null)
			cond.and(ee.categoriaId.eq(categoriaId));
		var sql = q.from(ee).where(cond).orderBy(ee.orden.asc());
		return sql.fetch();
	}

	@Override
	public Lugar obtenerPorId(Integer id) {
		return em.find(Lugar.class, id);
	}

	@Override
	public void guardar(Lugar objeto) {
		em.persist(objeto);
	}

	@Override
	public void desactivarPorId(Integer id) {
		var ee = QLugar.lugar;
		var upd = new JPAUpdateClause(em, ee);
		upd.set(ee.activo, false);
		upd.where(ee.id.eq(id));
		upd.execute();
	}
}