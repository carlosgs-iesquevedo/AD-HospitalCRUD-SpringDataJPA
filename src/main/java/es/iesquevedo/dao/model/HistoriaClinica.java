package es.iesquevedo.dao.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
// Aquí no haría falta espeficificar el nombre de la tabla porque JPA ya lo hace por convención de nombres.
// Convierte el nombre de la clase a minúsculas y separa cada palabra con guiones bajos.
@Table(name = "historia_clinica")
@Builder
@ToString
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HistoriaClinica {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "historia_id")
  private Long id;
  private String diagnostico;
  private LocalDate fechaAdmision;
  @ManyToOne
  @JoinColumn(name = "paciente_id", nullable = false)
  private Paciente paciente;
  @ManyToOne
  @JoinColumn(name = "medico_id", nullable = false)
  private Medico medico;
  @OneToMany(mappedBy = "historia", cascade = CascadeType.ALL, orphanRemoval = true)
  // Con @Builder.Default, Lombok usará esa lista también cuando el builder no especifique recetas.
  @Builder.Default
  private List<Receta> recetas = new ArrayList<>();
}
