package pe.cartonesdelpacifico.business;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cartopac.util.autorizacion.Autorizacion;

import lombok.RequiredArgsConstructor;
import pe.cartonesdelpacifico.business.dto.ExampleCmd;
import pe.cartonesdelpacifico.data.repository.ExampleRepository;

@Service
@RequiredArgsConstructor
public class ExampleService {

    private final ExampleRepository cuboRepository;

    public List<?> listar(Integer param) {
    	return cuboRepository.listar();
    }

    @Transactional
    public Integer metodoTransaccional(ExampleCmd dto, Autorizacion auth) {
        return 1;
    }

    
}
