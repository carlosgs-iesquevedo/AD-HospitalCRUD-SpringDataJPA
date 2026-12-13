package es.iesquevedo.domain.mappers;

import es.iesquevedo.dao.model.Medico;
import es.iesquevedo.domain.dto.MedicoDTO;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class MedicoDTOMapper
{
  public MedicoDTO toDTO(Medico medico) {
    if  (medico == null)
      return null;
    return MedicoDTO.builder()
            .id(medico.getId())
            .nombre(medico.getNombre())
      .build();
  }

  public Medico toEntity(MedicoDTO dto) {
    if (dto == null)
      return null;
    return Medico.builder()
            .id(dto.getId())
            .nombre(dto.getNombre())
            .build();
  }


  public List<MedicoDTO> toDTOList(List<Medico> medicos) {
    return medicos.stream()
        .map(this::toDTO)
        .collect(Collectors.toList());
  }

}