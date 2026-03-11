# ForoHub API

API REST desarrollada con **Spring Boot** para la gestión de tópicos de un foro.
El proyecto permite crear, listar y eliminar tópicos almacenados en una base de datos **PostgreSQL**.

---

# Tecnologías utilizadas

* Java 17
* Spring Boot
* Spring Data JPA
* PostgreSQL
* Maven
* Hibernate

---

# Estructura del proyecto

El proyecto sigue una arquitectura basada en capas:

```
controller
repository
model
service
security
dto
```

### Controller

Contiene los endpoints de la API.

### Repository

Interfaces que permiten acceder a la base de datos usando **Spring Data JPA**.

### Model

Entidades que representan las tablas de la base de datos.

---

# Endpoints disponibles

## Obtener todos los tópicos

GET

```
http://localhost:8080/topicos
```

Retorna una lista con todos los tópicos registrados.

---

## Crear un nuevo tópico

POST

```
http://localhost:8080/topicos
```

Ejemplo de JSON:

```
{
 "titulo": "Primer topico",
 "mensaje": "Probando API",
 "autor": "Iveth",
 "curso": "Spring Boot"
}
```

---

## Eliminar un tópico

DELETE

```
http://localhost:8080/topicos/{id}
```

Ejemplo:

```
http://localhost:8080/topicos/1
```

---

# Base de datos

El proyecto utiliza **PostgreSQL**.

Tabla utilizada:

```
topicos
```

Columnas:

```
id
titulo
mensaje
autor
curso
fecha_creacion
```

---

# Ejecución del proyecto

1. Clonar el repositorio

```
git clone https://github.com/IvethIveka/forohub.git
```

2. Abrir el proyecto en IntelliJ IDEA

3. Configurar la conexión a PostgreSQL en:

```
application.properties
```

4. Ejecutar la clase principal:

```
ForohubApplication
```

La API quedará disponible en:

```
http://localhost:8080
```

---

# Autor

Proyecto desarrollado por **Iveth Rivera** como parte del challenge **ForoHub - Alura Latam**.
