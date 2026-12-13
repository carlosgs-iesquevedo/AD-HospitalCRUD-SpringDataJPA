package es.iesquevedo.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Builder
@Data
@AllArgsConstructor
public class HistoriaClinicaDTO {
  private Long id;
  private String diagnostico;
  private LocalDate fechaAdmision;
  private Long pacienteId;
  private Long medicoId;
  private List<String> recetas; // Lista de nombres de medicamentos
}
