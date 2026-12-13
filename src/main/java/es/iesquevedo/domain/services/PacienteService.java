package es.iesquevedo.domain.services;

import es.iesquevedo.dao.model.HistoriaClinica;
import es.iesquevedo.dao.model.Paciente;
import es.iesquevedo.dao.model.Usuario;
import es.iesquevedo.dao.repositories.HistoriaClinicaRepository;
import es.iesquevedo.dao.repositories.PacienteRepository;
import es.iesquevedo.domain.dto.PacienteDTO;
import es.iesquevedo.domain.dto.PacienteDTOAlta;
import es.iesquevedo.domain.error.PacienteNoEncontradoError;
import es.iesquevedo.domain.mappers.PacienteDTOMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {
    private final PacienteRepository pacienteRepository;
    private final PacienteDTOMapper pacienteDTOMapper;
    private final HistoriaClinicaRepository historiaRepository;

    public PacienteService (PacienteRepository pacienteRepository, PacienteDTOMapper pacienteDTOMapper, HistoriaClinicaRepository historiaRepository) {
        this.pacienteRepository =  pacienteRepository;
        this.pacienteDTOMapper = pacienteDTOMapper;
        this.historiaRepository = historiaRepository;
    }

    public List<PacienteDTO> getAll() {
        return pacienteDTOMapper.toDTOList(pacienteRepository.findAll());
    }

    public Long add(PacienteDTOAlta pacienteDTO) {
        return pacienteRepository.save(pacienteDTOMapper.toEntity(pacienteDTO)).getId();
    }

    public void update(PacienteDTO pacienteDTO) {
        Paciente pacienteActual = pacienteRepository.findById(pacienteDTO.getId())
            .orElseThrow(PacienteNoEncontradoError::new);
        pacienteRepository.save(pacienteDTOMapper.toEntity(pacienteDTO, pacienteActual));
    }

    public enum ResultadoBorrado {
        ELIMINADO,
        CONFIRMACION_REQUERIDA
    }

    public ResultadoBorrado delete(Long pacienteId, boolean confirmarHistorias) {
        // Buscar el paciente por su ID: si no lo encuentra, lanzamos un error
        Paciente paciente = pacienteRepository.findById(pacienteId)
            .orElseThrow(PacienteNoEncontradoError::new);
        // Si existe, comprobamos que tiene historias clínicas asociadas
        List<HistoriaClinica> historias =
            historiaRepository.findByPacienteId(pacienteId);
        boolean tieneHistorias = !historias.isEmpty();
        // Si tiene historias necesitamos confirmación para borrarlas
        if (tieneHistorias && !confirmarHistorias) {
            return ResultadoBorrado.CONFIRMACION_REQUERIDA;
        }

        // Si queremos que el usuario se mantenga en la base de datos lo ponemos a null para que no se borre en cascada,
        // y lo mismo con el paciente
        Usuario usuario = paciente.getUsuario();
        if (usuario != null) {
            usuario.setPaciente(null);
            paciente.setUsuario(null);
        }
        // Si tiene historias y se ha confirmado, lo borramos todo (historias y paciente)
        pacienteRepository.delete(paciente);
        return ResultadoBorrado.ELIMINADO;
    }


}
