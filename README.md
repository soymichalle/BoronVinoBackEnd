# boronvino-api

# 🍷 BoronVino API

**Backend REST API para BoronVino**

BoronVino API es el componente backend de la plataforma BoronVino, encargado de gestionar la lógica de negocio, el
acceso a los datos y la comunicación entre el frontend y los servicios de la aplicación.

El proyecto busca proporcionar una API REST organizada, segura y escalable para administrar usuarios, productos,
categorías, carritos de compra y pedidos, facilitando la gestión de las operaciones principales de la plataforma.

Actualmente, el proyecto se encuentra en fase de inicialización y desarrollo.

## 📖 Descripción del proyecto

BoronVino API tiene como objetivo centralizar las operaciones del sistema mediante una arquitectura por capas,
favoreciendo la separación de responsabilidades, la reutilización del código y el mantenimiento de la aplicación.

Entre las funcionalidades proyectadas se encuentran:

- **Autenticación y usuarios:** registro, inicio de sesión y administración de usuarios.
- **Productos y categorías:** consulta y administración del catálogo.
- **Carrito de compras:** gestión de productos seleccionados y cantidades.
- **Pedidos:** creación de órdenes.
- **Pagos:** gestión de la información asociada a los pagos.

## 👥 Equipo de desarrollo

| Integrante     | Rol               |
|----------------|-------------------|
| Andrés Ordoñez | Backend Developer |
| Cristian Velez | Backend Developer |
| Johan Gonzalez | Backend Developer |
| Kevin Garzón   | Backend Developer |
| Michalle Muñoz | Backend Developer |

*Los integrantes y roles se actualizarán conforme avance el desarrollo.*

## 🛠️ Tecnologías

| Tecnología   | Utilización                                          |
|--------------|------------------------------------------------------|
| Java         | Lenguaje de programación principal.                  |
| Spring Boot  | Framework para el desarrollo de la API REST.         |
| Spring Web   | Creación y gestión de endpoints REST.                |
| JWT          | Autenticación mediante tokens.                       |
| Swagger      | Documentación y exploración de endpoints.            |
| Maven        | Gestión de dependencias y construcción del proyecto. |
| Git & GitHub | Control de versiones y trabajo colaborativo.         |

*Las tecnologías y dependencias definitivas se confirmarán durante la configuración del proyecto.*

### Responsabilidad de las capas

| Capa         | Responsabilidad                                                           |
|--------------|---------------------------------------------------------------------------|
| `controller` | Recibir solicitudes HTTP y exponer los endpoints de la API.               |
| `dto`        | Definir los objetos de transferencia de datos entre cliente y servidor.   |
| `exception`  | Gestionar y centralizar el manejo de errores y excepciones.               |
| `model`      | Representar las entidades y estructuras principales del dominio.          |
| `repository` | Gestionar el acceso y persistencia de los datos.                          |
| `service`    | Implementar la lógica de negocio y coordinar las operaciones del sistema. |

## 📚 Documentación de la API

La API contará con documentación interactiva mediante **Swagger UI**, utilizando la especificación OpenAPI.

Esta herramienta permitirá:

- Consultar los endpoints disponibles.
- Visualizar los métodos HTTP y parámetros requeridos.
- Consultar los modelos de solicitud y respuesta.
- Probar las operaciones directamente desde el navegador.
- Consultar los códigos de respuesta y posibles errores.

### Requisitos previos

- Java JDK (versión definida en la configuración del proyecto).
- IntelliJ IDEA o un IDE compatible con Java.
- Git.
- Maven o Gradle, según el sistema de construcción seleccionado.

## 📍 Estado del proyecto

<ins>En desarrollo</ins>

El proyecto se encuentra en su fase inicial de configuración y organización de la estructura backend.

Las funcionalidades, endpoints y documentación técnica se incorporarán progresivamente durante los ciclos de desarrollo.

---

**BoronVino API** | Backend Development Team 🍷