package es.iesquevedo.dao.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pacientes",
    uniqueConstraints = @UniqueConstraint(
        name = "unique_nombre_fnac",
        columnNames = {"nombre", "fecha_nacimiento"})
    )
@Builder
@ToString
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Paciente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "paciente_id")
    private Long id;
    @Column(nullable = false)
    private String nombre;
    private LocalDate fechaNacimiento;
    private String telefono;
    // si queremos que el usuario se borre en cascada cuando se borre el paciente,
    // podemos poner cascade = CascadeType.REMOVE, pero en este caso vamos a mantenerlo en la base de datos
    // con valor null en la columna paciente_id  de usuario.
    //@OneToOne(mappedBy = "paciente", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    @OneToOne(mappedBy = "paciente", cascade = CascadeType.PERSIST)
    private Usuario usuario;
    // relación bidireccional con HistoriaClinica
    @Builder.Default
    @OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HistoriaClinica> historias = new ArrayList<>();
    // relación bidireccional con Cita
    // elimina todas las citas de un paciente cuando se elimina el paciente.
    @Builder.Default
    @OneToMany(mappedBy = "paciente", cascade = CascadeType.REMOVE)
    private List<Cita> citas = new ArrayList<>();
    // relación bidireccional con Factura
    // elimina todas las facturas de un paciente cuando se elimina el paciente.
    @Builder.Default
    @OneToMany(mappedBy = "paciente", cascade = CascadeType.REMOVE)
    private List<Factura> facturas = new ArrayList<>();
}
