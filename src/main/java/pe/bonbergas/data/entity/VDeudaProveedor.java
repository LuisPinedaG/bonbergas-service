package pe.bonbergas.data.entity;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(schema = "dbo")
@Data
public class VDeudaProveedor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private Integer proveedorId;
	private String serie;
	private String correlativo; 
	private LocalDate fechaRegistro;
	private Double montoTotal; 
	private Double pagoInicial;
	private Double totalPagado;
	private Double saldo;
	
}
