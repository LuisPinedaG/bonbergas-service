package pe.cartonesdelpacifico.data.entity.carpadb;

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(schema = "Cubo")
@Data
public class Reporte {

    @Id
    private Integer id;
    private String nombre;
    private String baseDatos;
    private Integer categoriaId;
    private String consulta;
    private Boolean activo;
    private Boolean plano;
}
