package pe.bonbergas.business.dto;

import lombok.Data;

@Data
public class CompraDetalleCmd {
    private Integer productoId;
    private Double precioUnitario;
    private Integer cantidad;
    private Integer cantidadVacioEntregado;
}
