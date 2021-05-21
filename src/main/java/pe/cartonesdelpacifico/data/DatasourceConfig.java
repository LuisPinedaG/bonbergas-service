package pe.cartonesdelpacifico.data;

import java.util.HashMap;

import javax.sql.DataSource;

import org.hibernate.dialect.HANAColumnStoreDialect;
import org.hibernate.dialect.SQLServer2008Dialect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DelegatingDataSource;
import org.springframework.jndi.JndiTemplate;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import lombok.extern.slf4j.Slf4j;

@Configuration
@Slf4j
public class DatasourceConfig {
	
	@Autowired
    private Environment env;
	
	@Bean
	public ObjectMapper objectMapper() {
		final var mapper = new ObjectMapper();

		mapper.configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		mapper.registerModule(new JavaTimeModule());
		mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
		return mapper;
	}
	
	/******** CARPADB ********/

	@Bean
    @Primary
    @ConfigurationProperties(prefix="ds.carpadb")
    public DataSource carpadbDataSource() {
		var jndiName = env.getProperty("ds.carpadb.jndi-name");
		if (jndiName != null) {
			try {
				var template = new JndiTemplate();
				var ds = (DataSource) template.lookup(jndiName);
				return new DelegatingDataSource(ds);
			} catch (Exception ex) {
				log.error("No se puede obtener el JNDI " + jndiName, ex);
				return null;
			}
		} else {
			return DataSourceBuilder.create().build();
		}
    }
	
	@Bean
    @Primary
    public LocalContainerEntityManagerFactoryBean carpadbEntityManager() {
        var em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(carpadbDataSource());
        em.setPackagesToScan("pe.cartonesdelpacifico.data.entity.carpadb");

        var vendorAdapter = new HibernateJpaVendorAdapter();
        em.setJpaVendorAdapter(vendorAdapter);
        var properties = new HashMap<String, Object>();
        properties.put("hibernate.hbm2ddl.auto", "none");
        properties.put("hibernate.format_sql", true);
        properties.put("hibernate.dialect", SQLServer2008Dialect.class.getName());
        em.setJpaPropertyMap(properties);

        return em;
    }
	
	@Bean
    @Primary
    public PlatformTransactionManager carpadbTransactionManager() {
        var transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(carpadbEntityManager().getObject());
        return transactionManager;
    }
	
	@Bean
	@Primary
    public JdbcTemplate carpadbJdbcTemplate() {
        return new JdbcTemplate(carpadbDataSource());
    }
	
	/******** HANA ********/
	
	@Bean
    @ConfigurationProperties(prefix="ds.hana")
    public DataSource hanaDataSource() {
		var jndiName = env.getProperty("ds.hana.jndi-name");
		if (jndiName != null) {
			try {
				var template = new JndiTemplate();
				var ds = (DataSource) template.lookup(jndiName);
				return new DelegatingDataSource(ds);
			} catch (Exception ex) {
				log.error("No se puede obtener el JNDI " + jndiName, ex);
				return null;
			}
		} else {
			return DataSourceBuilder.create().build();
		}
    }
	
	@Bean
    public LocalContainerEntityManagerFactoryBean hanaEntityManager() {
        var em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(hanaDataSource());
        em.setPackagesToScan("pe.cartonesdelpacifico.data.entity.hana");

        var vendorAdapter = new HibernateJpaVendorAdapter();
        em.setJpaVendorAdapter(vendorAdapter);
        var properties = new HashMap<String, Object>();
        properties.put("hibernate.hbm2ddl.auto", "none");
        properties.put("hibernate.format_sql", true);
        properties.put("hibernate.jdbc.lob.non_contextual_creation", true); // HANA no lo soporta
        properties.put("hibernate.dialect", HANAColumnStoreDialect.class.getName());
        em.setJpaPropertyMap(properties);

        return em;
    }
	
	@Bean
    public PlatformTransactionManager hanaTransactionManager() {
        var transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(hanaEntityManager().getObject());
        return transactionManager;
    }
	
	@Bean
    public JdbcTemplate hanaJdbcTemplate() {
        return new JdbcTemplate(hanaDataSource());
    }
	
	
//	@Bean
//	public ChainedTransactionManager carpadbXcarpadbDocsTransactionManager() {
//		return new ChainedTransactionManager(carpadbDataSource(), ds2);
//	}
	
}
