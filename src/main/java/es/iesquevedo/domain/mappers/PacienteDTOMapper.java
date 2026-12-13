package es.iesquevedo.domain.mappers;

import es.iesquevedo.dao.model.Paciente;
import es.iesquevedo.dao.model.Usuario;
import es.iesquevedo.domain.dto.PacienteDTO;
import es.iesquevedo.domain.dto.PacienteDTOAlta;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PacienteDTOMapper {
  public PacienteDTO toDTO(Paciente paciente) {
    if (paciente == null)
      return null;
    return PacienteDTO.builder()
        .id(paciente.getId())
        .nombre(paciente.getNombre())
        .fechaNacimiento(paciente.getFechaNacimiento())
        .telefono(paciente.getTelefono())
        .build();
  }

  public Paciente toEntity(PacienteDTO dto, Paciente paciente) {
    if  (dto == null)
      return null;
    return Paciente.builder()
        .id(paciente.getId())
        .nombre(dto.getNombre() != null ? dto.getNombre() : paciente.getNombre())
        .fechaNacimiento(dto.getFechaNacimiento() != null ? dto.getFechaNacimiento() : paciente.getFechaNacimiento())
        .telefono(dto.getTelefono() != null ? dto.getTelefono() : paciente.getTelefono())
        .usuario(paciente.getUsuario())
        .historias(paciente.getHistorias())
        .citas(paciente.getCitas())
        .facturas(paciente.getFacturas())
        .build();
  }

  public Paciente toEntity(PacienteDTOAlta dto) {
    if  (dto == null)
      return null;
    Usuario usuario = Usuario.builder()
        .username(dto.getUsername())
        .password(dto.getPassword())
        .build();
    Paciente paciente = Paciente.builder()
        .nombre(dto.getNombre())
        .fechaNacimiento(dto.getFechaNacimiento())
        .telefono(dto.getTelefono())
        .usuario(usuario)
        .build();
    // Establecemos la relación bidireccional entre Paciente y Usuario
    usuario.setPaciente(paciente);

    return paciente;
  }


  public List<PacienteDTO> toDTOList(List<Paciente> pacientes) {
    return pacientes.stream()
        .map(this::toDTO)
        .collect(Collectors.toList());
  }

}