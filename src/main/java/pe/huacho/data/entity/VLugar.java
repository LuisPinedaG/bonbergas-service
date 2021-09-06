package pe.huacho.data.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(schema = "Z")
@Data
public class VLugar {

	@Id
	private Integer id;
	private Integer categoriaId;
	private String nombre;
	private String descripcion;
	private String latitud;
	private String longitud;
	private String horarioAtencion;
	private Integer orden;
	private Boolean activo;
	
	private String categoria;
	private String categoriaColor;
	private String etiquetas;
	
}
