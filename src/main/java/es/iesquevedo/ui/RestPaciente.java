package es.iesquevedo.ui;

import es.iesquevedo.domain.dto.HistoriaClinicaDTO;
import es.iesquevedo.domain.dto.PacienteDTO;
import es.iesquevedo.domain.dto.PacienteDTOAlta;
import es.iesquevedo.domain.services.HistoriaClinicaService;
import es.iesquevedo.domain.services.PacienteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
public class RestPaciente {
  private final PacienteService pacienteService;
  private final HistoriaClinicaService historiaClinicaService;

  public RestPaciente(PacienteService pacienteService, HistoriaClinicaService historiaClinicaService) {
    this.pacienteService = pacienteService;
    this.historiaClinicaService = historiaClinicaService;
  }


  /**
   * Devuelve un status ok (200) y la lista de pacientes en el cuerpo de la respuesta.
   * Puede devolver una lista vacía si no hay pacientes en la base de datos.
   * @return Lista de pacientes en formato JSON
   */
  @GetMapping("/pacientes")
  public ResponseEntity<List<PacienteDTO>> getAll() {
    return ResponseEntity.ok(pacienteService.getAll());
  }

  /**
   * Devuelve un status ok (200) y la lista de historias clínicas en el cuerpo de la respuesta.
   * Puede devolver una lista vacía si no hay historias clínicas en la base de datos.
   * @return Lista de historias clínicas en formato JSON
   */
  @GetMapping("/pacientes/{id}/historias")
  public ResponseEntity<List<HistoriaClinicaDTO>> getAll(@PathVariable Long id) {
    return ResponseEntity.ok(historiaClinicaService.getAll(id));
  }

  /**
   * Crea un nuevo paciente.
   * Devuelve un status ok (200) y el ID del nuevo paciente en el cuerpo de la respuesta.
   * En una API REST, normalmente se devolvería un status 201 (Created) y la ubicación del nuevo recurso en el header "Location",
   * pero para simplificar, aquí devolvemos un 200 con el ID, que es lo que espera el frontend de ejemplo
   * @param pacienteDTO Datos del paciente a crear
   * @return ID del nuevo paciente
   */
  @PostMapping("/pacientes")
  public ResponseEntity<Long> nuevoPaciente(@RequestBody PacienteDTOAlta pacienteDTO) {
    return ResponseEntity.ok(pacienteService.add(pacienteDTO));
  }

  /**
   * Actualiza un paciente existente.
   * Devuelve un status ok (200).
   * En una API REST, normalmente se devolvería un status 201 (Created)
   * y la ubicación del nuevo recurso en el header "Location", pero para simplificar,
   * aquí devolvemos un 200.
   * @param id ID del paciente a actualizar
   * @param pacienteDTO Datos del paciente a actualizar
   */
  @PutMapping("/pacientes/{id}")
  public ResponseEntity<Void> actualizarPaciente(@PathVariable Long id,
                                        @RequestBody PacienteDTO pacienteDTO) {
    pacienteDTO.setId(id);
    pacienteService.update(pacienteDTO);
    return ResponseEntity.ok().build();
  }

  /**
   * Si el paciente tiene historias se debe pedir confirmación, si no, se elimina directamente
   *  el frontend debe manejar la confirmación y enviar el parámetro "confirm" en la petición DELETE
   *  En un primer intento al controlador le llegará confirm=false, y si el paciente tiene historias, se le pedirá al usuario que confirme la eliminación.
   *  Si el usuario confirma, se enviará otra petición DELETE con confirm=true para eliminar al paciente y sus historias.
   *  Si el paciente no tiene historias, se eliminará directamente sin necesidad de confirmación.
   *  La manera de informar al frontend de que se necesita confirmación es mediante el código de estado HTTP 409 (Conflict) y un mensaje en el cuerpo de la respuesta.
   *  En una API REST, se devolvería un status 204 (No Content) si la eliminación es exitosa..
   * @param id ID del paciente a eliminar
   * @param confirm Indica si se confirma la eliminación de un paciente con historias clínicas
   */
  @DeleteMapping("/pacientes/{id}")
  public ResponseEntity<String> eliminarPaciente(
      @PathVariable Long id,
      @RequestParam(defaultValue = "false") boolean confirm) {

    PacienteService.ResultadoBorrado resultado = pacienteService.delete(id, confirm);

    if (resultado == PacienteService.ResultadoBorrado.CONFIRMACION_REQUERIDA) {
      return ResponseEntity.status(HttpStatus.CONFLICT)
          .body("El paciente tiene historias clínicas. Por favor, comfirme su borrado.");
    }

    return ResponseEntity.noContent().build();
  }
}
