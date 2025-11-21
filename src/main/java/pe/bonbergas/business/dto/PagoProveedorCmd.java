package pe.bonbergas.business.dto;
 
import lombok.Data;

@Data
public class PagoProveedorCmd {
	private Integer compraId;
 	private Double monto;
 	private String observaciones;
}
