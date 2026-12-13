package es.iesquevedo.domain.mappers;

import es.iesquevedo.dao.model.HistoriaClinica;
import es.iesquevedo.dao.model.Medico;
import es.iesquevedo.dao.model.Paciente;
import es.iesquevedo.dao.model.Receta;
import es.iesquevedo.domain.dto.HistoriaClinicaDTO;
import es.iesquevedo.domain.dto.HistoriaClinicaDTOAlta;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class HistoriaClinicaDTOMapper
{
  public HistoriaClinicaDTO toDTO(HistoriaClinica historia) {
    if  (historia == null)
      return null;
    return HistoriaClinicaDTO.builder()
        .id(historia.getId())
        .diagnostico(historia.getDiagnostico())
        .fechaAdmision(historia.getFechaAdmision())
        .pacienteId(historia.getPaciente().getId())
        .medicoId(historia.getMedico().getId())
        // de recetas solo nos quedamos con el nombre del medicamento
        .recetas(historia.getRecetas().stream()
                .map(Receta::getMedicamento)
                .collect(Collectors.toList()))
        .build();
  }

  public HistoriaClinica toEntity(HistoriaClinicaDTO dto, HistoriaClinica historia) {
    if (dto == null)
      return null;
    HistoriaClinica historiaActualizar = HistoriaClinica.builder()
            .id(historia.getId())
            .diagnostico(dto.getDiagnostico() != null ? dto.getDiagnostico() : historia.getDiagnostico())
            .fechaAdmision(dto.getFechaAdmision() != null ? dto.getFechaAdmision() : historia.getFechaAdmision())
            // Mantener la referencia al paciente existente
            .paciente(historia.getPaciente())
            .medico(Medico.builder().id(dto.getMedicoId()).build())
            .build();

    for (String medicamento : dto.getRecetas()) {
      Receta receta = Receta.builder()
          .medicamento(medicamento)
          .historia(historiaActualizar)
          .build();
      historiaActualizar.getRecetas().add(receta);
    }

    return historiaActualizar;
  }

  public HistoriaClinica toEntity(HistoriaClinicaDTOAlta dto) {
    if (dto == null) {
      return null;
    }

    HistoriaClinica historia = HistoriaClinica.builder()
        .diagnostico(dto.getDiagnostico())
        .fechaAdmision(dto.getFechaAdmision())
        .paciente(Paciente.builder().id(dto.getPacienteId()).build())
        .medico(Medico.builder().id(dto.getMedicoId()).build())
        .build();

    for (String medicamento : dto.getRecetas()) {
      Receta receta = Receta.builder()
          .medicamento(medicamento)
          .historia(historia)
          .build();

      historia.getRecetas().add(receta);
    }

    return historia;
  }


  public List<HistoriaClinicaDTO> toDTOList(List<HistoriaClinica> historias) {
    return historias.stream()
        .map(this::toDTO)
        .collect(Collectors.toList());
  }

}