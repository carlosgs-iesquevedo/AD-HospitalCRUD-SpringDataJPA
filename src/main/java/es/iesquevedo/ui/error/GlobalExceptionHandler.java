package es.iesquevedo.ui.error;

import es.iesquevedo.domain.error.HistoriaNoEncontradaError;
import es.iesquevedo.domain.error.PacienteDuplicadoError;
import es.iesquevedo.domain.error.PacienteNoEncontradoError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(PacienteDuplicadoError.class)
    public ResponseEntity<String> handleForeignKetException(PacienteDuplicadoError e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }
    @ExceptionHandler(PacienteNoEncontradoError.class)
    public ResponseEntity<String> handleNotFoundError(PacienteNoEncontradoError e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
    @ExceptionHandler(HistoriaNoEncontradaError.class)
    public ResponseEntity<String> handleNotFoundError(HistoriaNoEncontradaError e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
}
