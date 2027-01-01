# Sistema de Control de Rescate y Adopción Animal

## Actividad 5 - Design System

Biblioteca de componentes visuales desarrollada mediante
HTML5 y CSS3 puro, sin frameworks ni JavaScript.

## Componentes disponibles

- Variables CSS y colores corporativos.
- Botones primario, secundario y de peligro.
- Campos de formulario.
- Tarjetas de información de animales.
- Etiquetas de urgencia alta, media y baja.
- Diseño adaptable a dispositivos móviles.

## Guía básica de uso

Para utilizar la biblioteca desde un documento HTML
ubicado en la carpeta principal, se debe vincular
la hoja de estilos:

```html
<link rel="stylesheet" href="css/style.css">
```

### Botones

```html
<button class="btn btn-primario">Reportar rescate</button>
<button class="btn btn-secundario">Consultar</button>
<button class="btn btn-peligro">Eliminar</button>
```

### Campos de formulario

```html
<input type="text" class="form-control">
<select class="form-control">
    <option>Perros</option>
</select>
```

### Tarjetas

```html
<article class="card">
    <h3>Max</h3>
    <p>Categoría: Perro</p>
</article>
```

### Etiquetas de urgencia

```html
<span class="badge badge-alta">Alta</span>
<span class="badge badge-media">Media</span>
<span class="badge badge-baja">Baja</span>
```

## Demostración

Abrir el archivo ui-kit/index.html en un navegador
para visualizar los componentes desarrollados.

## Autor

Jean Francisco Lescano Mejía

Universidad Técnica de Manabí

Ingeniería en Tecnologías de la Información

Desarrollo de Sistemas Informáticos

---

## Actividad 8 - Desarrollo del Backend y API REST

Se implementó el backend del Sistema de Control de Rescate
y Adopción Animal mediante una API REST, permitiendo crear,
consultar, actualizar y eliminar casos de rescate animal.

### Tecnologías utilizadas

- Java (proyecto configurado para Java 21).
- Spring Boot.
- Spring Data JPA.
- Hibernate.
- Base de datos H2.
- Maven Wrapper.
- Postman.

### Ejecución del backend

Desde la carpeta principal del proyecto, ejecutar en CMD:

```cmd
cd backend
mvnw.cmd spring-boot:run
```

URL base del servidor:

http://localhost:8080

### Configuración de la base de datos

- Motor: H2 en memoria.
- Consola: http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:rescatedb
- Usuario: sa
- Contraseña: vacía.
- Puerto del servidor: 8080.

La configuración se encuentra en el archivo
`backend/src/main/resources/application.properties`.

No se requieren variables de entorno adicionales para
la ejecución local.

La base de datos es temporal y sus registros se eliminan
al detener el servidor. Esta configuración está destinada
al entorno de desarrollo local.

### Endpoints de la API REST

| Método | Ruta | Operación | Respuesta exitosa |
| --- | --- | --- | --- |
| GET | /rescates | Consultar todos los rescates | 200 OK |
| GET | /rescates/{id} | Consultar un rescate | 200 OK |
| POST | /rescates | Registrar un rescate | 201 Created |
| PUT | /rescates/{id} | Actualizar un rescate | 200 OK |
| DELETE | /rescates/{id} | Eliminar un rescate | 204 No Content |

### Ejemplo de solicitud POST

```json
{
    "titulo": "Rescate de Max",
    "descripcion": "Perro que requiere atencion veterinaria.",
    "categoria": "Perro",
    "urgencia": "Alta",
    "estado": "Rescatado"
}
```

El identificador se genera automáticamente y los campos
de texto son obligatorios.

### Pruebas de funcionamiento

Se verificaron satisfactoriamente los cinco endpoints
mediante Postman y se comprobó el almacenamiento,
la actualización y la eliminación de registros mediante
la consola de administración H2.

### Validación de campos obligatorios

Se realizó una prueba adicional mediante Postman, enviando
una solicitud POST a /rescates con el campo titulo vacío.

El servidor respondió con el código HTTP 400 Bad Request,
comprobando el funcionamiento de las validaciones
implementadas mediante Jakarta Validation (@NotBlank y @Valid).

### Control de versiones

El desarrollo del backend se realizó en la rama
`feature/backend-api`, siguiendo la metodología Gitflow.