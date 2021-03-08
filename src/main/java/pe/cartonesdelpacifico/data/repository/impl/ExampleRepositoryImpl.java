package pe.cartonesdelpacifico.data.repository.impl;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import pe.cartonesdelpacifico.data.repository.ExampleRepository;

@Repository
public class ExampleRepositoryImpl implements ExampleRepository {

    @Autowired
    private JdbcTemplate jdbc;

	@Override
	public List<String> listar() {
		return Arrays.asList(jdbc.getClass().getName());
	}



}
