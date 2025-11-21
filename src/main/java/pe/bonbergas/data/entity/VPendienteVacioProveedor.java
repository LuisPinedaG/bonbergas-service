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
public class VPendienteVacioProveedor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private Integer proveedorId; 
	private Integer productoVacioId; 
	private Integer compraId; 
	private String numeroCompra; 
	private LocalDate fechaRegistro;
	private String producto; 
	private Integer pesoKg; 
	private Integer totalComprados; 
	private Integer entregaInicial; 
	private Integer entregados;  
	private Integer vaciosPendientes;  
	
	 
}
