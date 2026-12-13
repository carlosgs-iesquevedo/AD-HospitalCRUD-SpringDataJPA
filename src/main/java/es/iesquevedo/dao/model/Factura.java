package es.iesquevedo.dao.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "facturas")
@Builder
@ToString
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Factura {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "factura_id")
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "paciente_id", nullable = false)
  private Paciente paciente;

  @Column(precision = 10, scale = 2)
  private BigDecimal cantidad;

  private LocalDate fechaPago;
}
