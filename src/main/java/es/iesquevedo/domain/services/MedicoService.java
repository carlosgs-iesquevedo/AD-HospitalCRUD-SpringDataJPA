package es.iesquevedo.domain.services;

import es.iesquevedo.dao.repositories.MedicoRepository;
import es.iesquevedo.domain.dto.MedicoDTO;
import es.iesquevedo.domain.mappers.MedicoDTOMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicoService {
    private final MedicoRepository medicoRepository;
    private final MedicoDTOMapper medicoDTOMapper;

    public MedicoService(MedicoRepository medicoRepository, MedicoDTOMapper medicoDTOMapper) {
        this.medicoRepository =  medicoRepository;
        this.medicoDTOMapper = medicoDTOMapper;
    }

    public List<MedicoDTO> getAll() {
        return medicoDTOMapper.toDTOList(medicoRepository.findAll());
    }

}
