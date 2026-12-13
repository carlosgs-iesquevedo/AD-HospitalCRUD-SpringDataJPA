# Contexto de persistencia
* El contexto de persistencia es el entorno en el que se gestionan las entidades y sus relaciones.
* Se encarga de mantener el estado de las entidades y sincronizar los cambios con la base de datos.
* El *EntityManager* es el encargado de gestionar el ciclo de vida de las entidades y sus relaciones, así como de ejecutar las consultas JPQL o SQL nativas.
* Se inyecta con @PersistenceContext en los repositorios, servicios o componentes que necesiten acceder a la base de datos
  con un mayor control de la transaccionalidad.
```
    @PersistenceContext
    EntityManager entityManager;
```
* Permite operar con las entidades de forma más flexible y personalizada que usando los repositorios de Spring Data JPA.
* Se puede usar para realizar operaciones de persistencia y consulta de forma más controlada.

## Ciclo de vida de una entidad en el contexto de persistencia
* Esquema de ciclo de vida de una entidad en el contexto de persistencia:
```Mermaid
stateDiagram-v2
    [*] --> New: new

    New --> Managed: persist
    Managed --> Detached: detach / clear
    Detached --> Managed: merge (copia gestionada)
    Managed --> Removed: remove
    Removed --> Managed: persist

    [*] --> Managed: find
```

## Operaciones disponibles en el contexto de persistencia
* Las operaciones disponibles son:
    * persist(): para pasar una entidad de estado Transient a Persisted.
    * detach(): para pasar una entidad de estado Persisted a Detached.
    * merge(): para actualizar una entidad existente.
    * remove(): para eliminar una entidad existente.
    * refresh(): para sincronizar una entidad con la base de datos.
    * find(): para buscar una entidad por su clave primaria.
    * flush(): para sincronizar los cambios pendientes con la base de datos.
    * clear(): para eliminar todas las entidades del contexto de persistencia.
