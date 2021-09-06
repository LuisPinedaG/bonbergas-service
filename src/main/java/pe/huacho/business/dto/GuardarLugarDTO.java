package pe.huacho.business.dto;

import java.util.List;

import lombok.Data;
import pe.huacho.data.entity.Contacto;
import pe.huacho.data.entity.Lugar;
import pe.huacho.data.entity.LugarEtiqueta;
import pe.huacho.data.entity.Multimedia;

@Data
public class GuardarLugarDTO {

	private Lugar lugar;
	private List<LugarEtiqueta> listaLugarEtiqueta;
	private List<Contacto> listaContacto;
	private List<Multimedia> listaMultimedia;
	
	private List<Integer> elimLugarEtiqueta;
	private List<Integer> elimContactos;
	private List<Integer> elimMultimedia;
}
