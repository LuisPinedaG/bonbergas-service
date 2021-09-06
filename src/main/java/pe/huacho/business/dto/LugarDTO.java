package pe.huacho.business.dto;

import java.util.List;

import lombok.Data;
import pe.huacho.data.entity.Etiqueta;
import pe.huacho.data.entity.Lugar;
import pe.huacho.data.entity.Multimedia;
import pe.huacho.data.entity.VContacto;

@Data
public class LugarDTO {

	private Lugar lugar;
	private List<VContacto> contactos;
	private List<Etiqueta> etiquetas;
	private List<Multimedia> multimedias;
}
