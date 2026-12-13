package es.iesquevedo.dao.repositories;

import es.iesquevedo.dao.model.HistoriaClinica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

// No es obligatorio @Repository ya que Spring al ver que hereda de JpaRepository le añade este aspecto.
// Aún así conviene ponerlo para facilitarle el trabajo
@Repository
public interface HistoriaClinicaRepository extends JpaRepository<HistoriaClinica, Long> {

  List<HistoriaClinica> findByPacienteId(Long pacienteId);

}
