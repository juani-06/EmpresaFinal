# EmpresaFinal – Aplicación de Nóminas

## Descripción

Aplicación web de gestión de empleados y nóminas desarrollada con Java, Spring Boot y MySQL. El proyecto parte de una aplicación anterior realizada con Spring MVC y se está adaptando para incorporar servicios REST que devuelvan información en formato JSON.

## Tecnologías utilizadas

- Java 21
- Spring Boot 4.2.0
- Spring MVC
- Maven
- MySQL
- JSP y JSTL
- REST y JSON
- Postman

## Trabajo realizado

### 1. Migración a Spring Boot
- Adaptación del proyecto Maven para utilizar Spring Boot.
- Configuración de la clase principal `WebAppInitializer`.
- Configuración de las vistas JSP.
- Configuración del servidor Tomcat integrado.

### 2. Base de datos
- Creación de la base de datos `calculanomina`.
- Creación de las tablas `Empleados` y `Nominas`.
- Conexión de la aplicación con MySQL.
- Inserción de empleados y nóminas de prueba.

### 3. Aplicación web
- Consulta del listado de empleados.
- Conexión de las vistas con Spring Boot.
- Comprobación de que los datos se muestran correctamente.

### 4. Servicios REST
- Preparación del controlador `EmpleadoRestController`.
- Creación del endpoint para consultar los empleados en formato JSON.

## Estado actual

- [x] Adaptar el proyecto a Spring Boot.
- [x] Configurar las vistas JSP.
- [x] Crear la base de datos `calculanomina` y sus tablas.
- [x] Conectar la aplicación con MySQL.
- [x] Añadir empleados y nóminas de prueba.
- [x] Comprobar que el listado de empleados funciona.
- [ ] Crear el controlador REST `EmpleadoRestController`.
- [ ] Comprobar la respuesta JSON.
- [ ] Implementar el resto de servicios REST.
- [ ] Realizar las pruebas con Postman.
- [ ] Subir los cambios a GitHub y crear una nueva etiqueta.
- [ ] Preparar el ZIP para la entrega.

## Base de datos

Nombre: `calculanomina`

Tablas:
- `Empleados`
- `Nominas`

## Autor

Proyecto realizado como práctica de Desarrollo de Aplicaciones Web (DAW).