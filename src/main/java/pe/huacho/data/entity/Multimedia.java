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
public class Multimedia {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String tabla;
	private Integer tablaId;
	private byte[] media;
	private String nombreArchivo;
	private String contentType;
	private String descripcion;
}
