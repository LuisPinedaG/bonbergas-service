package pe.huacho.data.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(schema = "Z")
@Data
public class VContacto {

	@Id
	private Integer id;
	private Integer lugarId;
	private Integer tipoContactoId;
	private String valorVisible;
	private String link;
	
	private String tipoContacto;
	private String tipoContactoColor;
	private String tipoContactoIcono;
	
}
