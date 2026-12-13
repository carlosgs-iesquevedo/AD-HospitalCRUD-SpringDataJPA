# Repositorios en Spring Data JPA
* Los repositorios son interfaces que extienden de JpaRepository o CrudRepository 
* Permite realizar operaciones de persistencia y consulta sobre las entidades sin necesidad de implementar métodos.
* Spring Data JPA genera automáticamente la implementación de los métodos de los repositorios en tiempo de ejecución 
de varias maneras:
  * Basándose en el nombre del método.
  * Usando consultas JPQL o SQL personalizadas con @Query.
  * Usando especificaciones de consulta vía *Query by Example*.
  * Usando especificaciones de consulta vía *Specifications* y *Criteria API*.
* No hace falta usar *row mappers* como en Spring JDBC, ya que Spring Data JPA se encarga de mapear automáticamente 
los resultados de las consultas a objetos de entidad.
* Hay métodos predefinidos en JpaRepository y CrudRepository para realizar operaciones CRUD básicas, 
y que por tanto no es necesario declarar en la interfaz como:
  * save(): para guardar o actualizar una entidad.
  * findById(): para buscar una entidad por su clave primaria.
  * findAll(): para buscar todas las entidades de un tipo.
  * deleteById(): para eliminar una entidad por su clave primaria.
  * count(): para contar el número de entidades de un tipo.