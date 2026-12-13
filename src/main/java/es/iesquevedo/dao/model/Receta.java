package es.iesquevedo.dao.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "recetas")
@Builder
@ToString
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Receta {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "receta_id")
  private Long id;
  private String medicamento;
  private String dosis;
  @ManyToOne
  @JoinColumn(name = "historia_id", nullable = false)
  private HistoriaClinica historia;
}
