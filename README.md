# 📰 Noticias JavaFX

Aplicación de escritorio de noticias desarrollada en **JavaFX** con base de datos **SQLite**, usando el patrón **Maestro-Detalle**.

## Funcionalidades

- Carga automática de las noticias desde la base de datos al iniciar la aplicación
- Lista de noticias que muestra únicamente los títulos
- Al seleccionar una noticia se muestra su detalle: título, autor, fecha, tema, contenido e imagen
- Botón **"Marcar como Favorito"** que guarda la noticia en la base de datos
- El botón se deshabilita automáticamente si la noticia seleccionada ya es favorita
- Botón **"Mostrar Favoritos" / "Mostrar Todo"** para alternar entre la lista completa y solo las favoritas
- Mensaje informativo cuando no hay noticias favoritas
- Persistencia de datos: las favoritas se mantienen al cerrar y volver a abrir la aplicación

## Tecnologías

- Java
- JavaFX (FXML y Scene Builder)
- SQLite (sqlite-jdbc)
- Maven

## Modelo de datos

| Tabla | Columnas |
|---|---|
| **Autores** | idAutor (PK), NombreAutor, ApellidoAutor |
| **Temas** | idTema (PK), TipoTema |
| **Noticias** | idNoticia (PK), Titulo, idAutor (FK), idTema (FK), Descripcion, FechaNoticia, Imagen |
| **NoticiasFavoritas** | idNoticia (PK, FK) |

## Capturas de pantalla

### Vista principal
![Vista principal](ProjectCapture/Noticias-Todos-Sin-Seleccion.png)

### Detalle de la noticia
![Detalle de la noticia](ProjectCapture/Noticias-Todos-Seleccion-Item.png)

### Botón deshabilitado (noticia ya favorita)
![Botón deshabilitado (noticia ya favorita)](ProjectCapture/Noticias-Todos-disabled-Item.png)

### Noticias favoritas Sin Seleccionar
![Noticias favoritas Sin Seleccionar](ProjectCapture/Noticias-Favorite-Sin-Seleccion.png)

### Noticias favoritas
![Noticias favoritas](ProjectCapture/Noticias-Favorite-Seleccion-Item-Disabled-Button.png)

## Cómo ejecutarlo

1. Clona el repositorio.
2. Ábrelo en IntelliJ IDEA como proyecto Maven (abriendo el archivo `pom.xml`).
3. Espera a que Maven descargue las dependencias.
4. Ejecuta la clase `Launcher`.

La base de datos se encuentra en `src/Base Datos/Noticias.db`.