package pe.bonbergas.data.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(schema = "dbo")
@Data
public class VProveedores {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String ruc;
	private String nombre; 
	private String direccion; 
	private String telefono; 
	private Boolean activo;
	private Double deuda;
	private Integer vaciosPendientes_5kg;
	private Integer vaciosPendientes_10kg;
	private Integer vaciosPendientes_45kg;
}
 