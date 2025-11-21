package pe.bonbergas.data.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;
import java.time.LocalDate;
@Entity
@Table(schema = "dbo")
@Data
public class VComprasResumen {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String serie;
	private String correlativo; 
	private LocalDate fechaRegistro;
	private Integer proveedorId;
	private String proveedor; 
	private Integer estadoId;
	private String estado; 
	private Double pagoInicial;
	private Double montoTotal; 
	//private LocalDate FechaAnulacion;
	private String observaciones; 
   
}
