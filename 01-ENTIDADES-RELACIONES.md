# Capa de persistencia: Entidades y Relaciones

## Entidades
* Cada clase de entidad anotada con @Entity representa una tabla en la base de datos o varias tablas, por ejemplo, si hay un diseño de modelo con herencia.
* Definir el nombre de la tabla con @Table(name = "nombre_tabla") si el nombre de la clase no coincide con el nombre de la tabla.
* Los atributos de la clase, si no se indica lo contrario, representan columnas de la tabla. 
* Si algún atributo no debe ser persistido, se puede anotar con @Transient.
* Definir el nombre de la columna con @Column(name = "nombre_columna") cuando el nombre del atributo no coincide con el nombre de la columna.
* Definir la clave primaria con @Id y @GeneratedValue(strategy = GenerationType.IDENTITY) si es autoincremental.
* Indicar campos obligatorios con @Column(nullable = false)
* Indicar campos únicos con @Column(unique = true) o con uniqueConstraints para claves únicas compuestas:
```
@Table(uniqueConstraints = @UniqueConstraint(
        name = "nombre_constraint",
        columnNames = {"columna1", "columna2"}))
```

## Relaciones entre entidades
* Las relaciones entre entidades se definen con @OneToMany, @ManyToOne, @OneToOne, @ManyToMany
* Pueden ser unidireccionales o bidireccionales, dependiendo de si se necesita acceder a la relación desde ambas entidades o solo desde una.

### *@OneToOne* 
* En las relaciones bidireccionales, el propietario es el que tiene la clave foránea y se suele anotar con @JoinColumn.
* En las relaciones unidireccionales, se puede usar @JoinColumn para especificar la clave foránea, aunque JPA puede deducirlo si no se especifica.
* Se debe indicar el lado propietario de la relación con mappedBy="nombre_atributo" en la entidad que no es propietaria.
* Un caso especial es cuando se quiere que la relación sea opcional, es decir, que un objeto pueda existir sin el otro. 
En ese caso, se puede usar @OneToOne(optional = true) y @JoinColumn(nullable = true) en el lado propietario. 
Estos son los valores por defecto, así que no hace falta especificarlos.
* Otro caso es cuando se quiere que las dos entidades tengan el mismo id. Para este caso se usa @MapsId en el lado propietario.

### *@ManyToOne y @OneToMany*
* En las relaciones bidireccionales, el propietario es el que tiene la clave foránea y es el del lado @ManyToOne
* El lado propietario *(owner)* puede anotarse con @JoinColumn si se quiere personalizar el nombre de la columna de la clave foránea, 
aunque JPA puede deducirlo si no se especifica.
* En una relación bidireccional el lado inverso se anota con mappedBy="nombre_atributo" en la entidad que no es propietaria.
* Evitar relaciones bidireccionales innecesarias, ya que pueden complicar el modelo y generar problemas de rendimiento.
* El lado *Many* se puede implementar con una lista *(List)* o un conjunto *(Set)*, dependiendo de si se quiere permitir duplicados o no.

### *@ManyToMany*
* En las relaciones @ManyToMany, la tabla de unión se puede personalizar con @JoinTable. 
Esta tabla contendrá las claves foráneas de ambas entidades y puede tener un nombre y columnas personalizados.
* Se suele usar @JoinColumn en el lado propietario de la relación.
* Se usa mappedBy en el otro lado para indicar la relación inversa.
* Una relación N:N se puede modelizar con @ManyToMany, pero también se puede modelizar con dos relaciones 1:N y una entidad intermedia que represente la relación.
* Como regla práctica: usa @ManyToMany directo cuando la tabla de unión solo representa la asociación y no necesitas acceder a datos propios de esa relación.
* Si la relación tiene atributos propios, como es el caso de tabla `citas`, modela la tabla como una entidad intermedia (Cita) con dos @ManyToOne. Así puedes consultar y modificar esos atributos.

### Operaciones en cascada
* Las operaciones en cascada permiten que las operaciones realizadas en una entidad se propaguen a las entidades relacionadas. 
* Por ejemplo, si se elimina un objeto, también se pueden eliminar los objetos relacionados usando la opción CascadeType.REMOVE.
* La opción CascadeType.ALL incluye todas las operaciones de persistencia, actualización y eliminación.

### La opción orphanRemoval
* La opción orphanRemoval permite que los objetos huérfanos se eliminen automáticamente cuando se eliminan de la colección de la entidad propietaria.
* Aplicable a relaciones @OneToMany y @OneToOne.
