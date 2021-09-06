package pe.huacho.data.repository.impl;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPADeleteClause;
import com.querydsl.jpa.impl.JPAQuery;

import pe.huacho.data.entity.Contacto;
import pe.huacho.data.entity.QContacto;
import pe.huacho.data.entity.QVContacto;
import pe.huacho.data.entity.VContacto;
import pe.huacho.data.repository.ContactoRepository;

@Repository
public class ContactoRepositoryImpl implements ContactoRepository {

	@PersistenceContext
	private EntityManager em;
	
	@Override
	public List<Contacto> listar(Integer lugarId) {
		var q = new JPAQuery<Contacto>(em);
		var ee = QContacto.contacto;
		var cond = new BooleanBuilder();
		cond.and(ee.lugarId.eq(lugarId));
		var sql = q.from(ee).where(cond).orderBy(ee.tipoContactoId.asc());
		return sql.fetch();
	}
	
	@Override
	public List<VContacto> listarVista(Integer lugarId) {
		var q = new JPAQuery<VContacto>(em);
		var ee = QVContacto.vContacto;
		var cond = new BooleanBuilder();
		cond.and(ee.lugarId.eq(lugarId));
		var sql = q.from(ee).where(cond).orderBy(ee.tipoContacto.asc());
		return sql.fetch();
	}

	@Override
	public Contacto obtenerPorId(Integer id) {
		return em.find(Contacto.class, id);
	}

	@Override
	public void guardar(Contacto objeto) {
		em.persist(objeto);
	}

	@Override
	public void eliminarPorId(Integer id) {
		var ee = QContacto.contacto;
		var del = new JPADeleteClause(em, ee);
		del.where(ee.id.eq(id));
		del.execute();
	}
}