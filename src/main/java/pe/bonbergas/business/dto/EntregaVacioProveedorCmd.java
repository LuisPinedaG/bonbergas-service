package pe.bonbergas.business.dto;

import lombok.Data;

@Data
public class EntregaVacioProveedorCmd {
	private Integer compraDetalleId;
	private Integer productoId;
 	private Integer cantidad;
 	private String observaciones;
}
 