# Ejercicio individual

## Objetivo

Desarrollar un cliente REST que consuma datos de una API protegida con
JWT, demostrando dominio tanto del consumo de servicios REST como del
uso de tokens de autenticación.

## Descripción

El estudiante deberá construir una pequeña aplicación Spring Boot con
las siguientes características:

### Autenticación inicial:

Hacer una petición POST a un endpoint de login de una API REST (puede
ser un microservicio propio o provisto por el docente), enviando usuario
y contraseña.

### Obtención y manejo del token JWT:

Al autenticarse exitosamente, debe capturar el token JWT recibido en la
respuesta.

### Consumo protegido:

Utilizando RestTemplate, deberá hacer una nueva petición GET a un
endpoint protegido (por ejemplo /perfil o /productos), enviando el token
JWT en la cabecera Authorization.

### Visualización de datos:

Mostrar en consola o en una vista HTML los datos obtenidos desde el
servicio externo.

## Ejecución del Proyecto

### 1. Ejecutar la API protegida (servidor)

La API debe estar corriendo en el puerto **9090**.

Endpoints utilizados: - `POST http://localhost:9090/auth/login` -
`GET http://localhost:9090/api/productos/listar`

### 2. Ejecutar el Cliente REST

El proyecto cliente se inicia normalmente con Spring Boot.

Luego acceder a:

    http://localhost:8080/ver-productos

El cliente: 1. Solicita un token JWT a la API\
2. Consume el endpoint protegido\
3. Muestra los productos en una vista Thymeleaf

![Imagen 1](img/foto1.png)
![Imagen 2](img/foto2.png)
![Imagen 3](img/foto3.png)

