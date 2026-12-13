package es.iesquevedo.dao.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
// Aquí sí hace falta indicar el nombre de la tabla porque asumiría que la tabla se llama "médico".
@Table(name = "medicos")
@Builder
@ToString
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Medico {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "medico_id")
  private Long id;
  @Column(nullable = false)
  private String nombre;
  @Column(unique = true)
  private String especialidad;
  private String telefono;
}
