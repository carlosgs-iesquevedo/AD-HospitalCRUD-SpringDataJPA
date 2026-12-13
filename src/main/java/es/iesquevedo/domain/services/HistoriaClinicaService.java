package es.iesquevedo.domain.services;

import es.iesquevedo.dao.model.HistoriaClinica;
import es.iesquevedo.dao.repositories.HistoriaClinicaRepository;
import es.iesquevedo.domain.dto.HistoriaClinicaDTO;
import es.iesquevedo.domain.dto.HistoriaClinicaDTOAlta;
import es.iesquevedo.domain.error.HistoriaNoEncontradaError;
import es.iesquevedo.domain.mappers.HistoriaClinicaDTOMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HistoriaClinicaService {
  private final HistoriaClinicaRepository historiaClinicaRepository;
  private final HistoriaClinicaDTOMapper historiaClinicaDTOMapper;

  public HistoriaClinicaService(HistoriaClinicaRepository historiaClinicaRepository,
                                HistoriaClinicaDTOMapper historiaClinicaDTOMapper) {
    this.historiaClinicaRepository = historiaClinicaRepository;
    this.historiaClinicaDTOMapper = historiaClinicaDTOMapper;
  }

  public List<HistoriaClinicaDTO> getAll(Long pacienteId) {
    return historiaClinicaDTOMapper.toDTOList(historiaClinicaRepository.findByPacienteId(pacienteId));
  }

  public Long add(HistoriaClinicaDTOAlta historiaDTO) {
    return historiaClinicaRepository.save(historiaClinicaDTOMapper.toEntity(historiaDTO)).getId();
  }

  public void update(HistoriaClinicaDTO historiaDTO) {
    HistoriaClinica historiaActual = historiaClinicaRepository.findById(historiaDTO.getId())
        .orElseThrow(HistoriaNoEncontradaError::new);

    historiaClinicaRepository.save(historiaClinicaDTOMapper.toEntity(historiaDTO, historiaActual));
  }

  public void delete(Long historiaId) {
    // Buscar el la historia clínica por su ID: si no lo encuentra, lanzamos un error
    HistoriaClinica historia = historiaClinicaRepository.findById(historiaId)
        .orElseThrow(HistoriaNoEncontradaError::new);
    historiaClinicaRepository.delete(historia);
  }

}
