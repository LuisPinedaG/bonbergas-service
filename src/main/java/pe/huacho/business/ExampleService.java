package pe.huacho.business;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import pe.huacho.business.dto.ExampleCmd;
import pe.huacho.data.repository.ExampleRepository;

@Service
@RequiredArgsConstructor
public class ExampleService {

    private final ExampleRepository cuboRepository;

    public List<?> listar(Integer param) {
    	return cuboRepository.listar();
    }

    @Transactional
    public Integer metodoTransaccional(ExampleCmd dto) {
        return 1;
    }

    
}
