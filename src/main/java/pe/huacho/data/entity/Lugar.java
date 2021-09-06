package pe.huacho.data.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(schema = "Z")
@Data
public class Lugar {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private Integer categoriaId;
	private String nombre;
	private String descripcion;
	private String latitud;
	private String longitud;
	private String horarioAtencion;
	private Integer orden;
	private Boolean activo;
	
}
