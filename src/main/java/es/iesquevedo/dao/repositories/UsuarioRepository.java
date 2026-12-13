package es.iesquevedo.dao.repositories;

import es.iesquevedo.dao.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
  // Consulta basada en el nombre del método
  Optional<Usuario> findByUsername(String username);
}


