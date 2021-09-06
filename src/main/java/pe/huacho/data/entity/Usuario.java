package pe.huacho.data.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(schema = "Z")
@Data
public class Usuario {
	
	@Id
	private String llave;
	private String clave;
	private String nombres;
	private Boolean activo;

}
