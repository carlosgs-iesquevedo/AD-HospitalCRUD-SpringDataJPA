package es.iesquevedo.ui;

import es.iesquevedo.domain.dto.MedicoDTO;
import es.iesquevedo.domain.services.MedicoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
public class RestMedico {
  private final MedicoService medicoService;

  public RestMedico(MedicoService medicoService) {
    this.medicoService = medicoService;
  }

  /**
   * Devuelve un status ok (200) y la lista de médicos en el cuerpo de la respuesta.
   * Puede devolver una lista vacía si no hay médicos en la base de datos.
   * @return Lista de médicos en formato JSON
   */
  @GetMapping("/medicos")
  public ResponseEntity<List<MedicoDTO>> getAll() {
    return ResponseEntity.ok(medicoService.getAll());
  }
}
