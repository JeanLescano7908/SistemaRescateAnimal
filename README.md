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