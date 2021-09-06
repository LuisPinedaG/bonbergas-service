package pe.huacho.data.repository.impl;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

import com.querydsl.jpa.impl.JPADeleteClause;

import pe.huacho.data.entity.LugarEtiqueta;
import pe.huacho.data.entity.QLugarEtiqueta;
import pe.huacho.data.repository.LugarEtiquetaRepository;

@Repository
public class LugarEtiquetaRepositoryImpl implements LugarEtiquetaRepository {

	@PersistenceContext
	private EntityManager em;
	
	@Override
	public void guardar(LugarEtiqueta objeto) {
		em.persist(objeto);
	}

	@Override
	public void eliminarPorId(Integer id) {
		var ee = QLugarEtiqueta.lugarEtiqueta;
		var del = new JPADeleteClause(em, ee);
		del.where(ee.id.eq(id));
		del.execute();
	}
}