package es.iesquevedo.dao.repositories;

import es.iesquevedo.dao.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicoRepository extends JpaRepository<Medico, Long> {
  // No es necesario definir métodos adicionales, ya que JpaRepository proporciona findAll(),
  // que es el único que estábamos usando en la app.
}
