package pe.bonbergas.api;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ApiResponse {

	@FunctionalInterface
	public interface ResponseExecutor<T> {
		T execute();
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static <T> ResponseEntity<T> execute(ResponseExecutor<T> executor) {
		try {
			T response = executor.execute();
			if (response instanceof ResponseEntity) {
				return (ResponseEntity) response;
			} else {
				return ResponseEntity.ok(response);
			}
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return new ResponseEntity(ExceptionUtils.getRootCause(e).getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}