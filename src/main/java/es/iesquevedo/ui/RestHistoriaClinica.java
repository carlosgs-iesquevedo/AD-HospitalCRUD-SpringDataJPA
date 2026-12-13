package es.iesquevedo.ui;

import es.iesquevedo.domain.dto.HistoriaClinicaDTO;
import es.iesquevedo.domain.dto.HistoriaClinicaDTOAlta;
import es.iesquevedo.domain.services.HistoriaClinicaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
public class RestHistoriaClinica {
  private final HistoriaClinicaService historiaClinicaService;

  public RestHistoriaClinica(HistoriaClinicaService historiaClinicaService) {
    this.historiaClinicaService = historiaClinicaService;
  }

  /**
   * Crea una nueva historia clínica.
   * Devuelve un status ok (200) y el ID de la nueva historia clínica en el cuerpo de la respuesta.
   * En una API REST, normalmente se devolvería un status 201 (Created) y la ubicación del nuevo recurso en el header "Location",
   * pero para simplificar, aquí devolvemos un 200 con el ID, que es lo que espera el frontend de ejemplo
   * @param historiaDTO Datos de la historia a crear
   * @return ID de la nueva historia clínica
   */
  @PostMapping("/historias")
  public ResponseEntity<Long> nuevaHistoria(@RequestBody HistoriaClinicaDTOAlta historiaDTO) {
    return ResponseEntity.ok(historiaClinicaService.add(historiaDTO));
  }

  /**
   * Actualiza una historia existente.
   * Devuelve un status ok (200).
   * En una API REST, normalmente se devolvería un status 201 (Created)
   * y la ubicación del nuevo recurso en el header "Location", pero para simplificar,
   * aquí devolvemos un 200.
   * @param historiaDTO Datos de la historia clínica a actualizar
   */
  @PutMapping("/historias")
  public ResponseEntity<Void> actualizarHistoriaClinica(@RequestBody HistoriaClinicaDTO historiaDTO) {
    historiaClinicaService.update(historiaDTO);
    return ResponseEntity.ok().build();
  }

  /**
   * Elimina una historia clínica.
   * Devuelve un status no content (204).
   * @param id ID de la historia clínica a eliminar
   */
  @DeleteMapping("/historias/{id}")
  public ResponseEntity<String> eliminarHistoriaClinica(@PathVariable Long id) {
    historiaClinicaService.delete(id);
    return ResponseEntity.noContent().build();
  }
}
