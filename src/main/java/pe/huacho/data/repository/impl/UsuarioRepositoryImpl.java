package pe.huacho.data.repository.impl;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPADeleteClause;
import com.querydsl.jpa.impl.JPAQuery;

import pe.huacho.data.entity.QUsuario;
import pe.huacho.data.entity.Usuario;
import pe.huacho.data.repository.UsuarioRepository;

@Repository
public class UsuarioRepositoryImpl implements UsuarioRepository {

	@PersistenceContext
	private EntityManager em;
	
	@Override
	public Usuario obtenerUsuarioPorLlave(String llave) {
		return em.find(Usuario.class, llave);
	}

	@Override
	public void guardar(Usuario usuario) {
		em.persist(usuario);
	}

	@Override
	public List<Usuario> listarUsuarios() {
		var q = new JPAQuery<Usuario>(em);
		var e = QUsuario.usuario;
		var sql = q.from(e).where(e.activo.isTrue());
		return sql.fetch();
	}

	@Override
	public void eliminar(String llave) {
		var e = QUsuario.usuario;
		new JPADeleteClause(em, e).where(e.llave.eq(llave)).execute();
	}

	@Override
	public Usuario iniciarSesion(String clave, String llave) {
		var q = new JPAQuery<Usuario>(em);
		var e = QUsuario.usuario;
		var cond = new BooleanBuilder();
		cond.and(e.clave.eq(clave));
		cond.and(e.llave.eq(llave));
		cond.and(e.activo.isTrue());
		var sql = q.from(e).where(cond);
		return sql.fetchFirst();
	}

}
