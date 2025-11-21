package pe.bonbergas.business.dto;

import java.util.List;

import lombok.Data;

@Data
public class CompraCmd {
    private String serie;
	private String correlativo;
	private Integer proveedorId;
	private Integer estadoId;
	private Double pagoInicial;
	private Double montoTotal;
	private String observaciones;
	private List<CompraDetalleCmd> detalles;
}
