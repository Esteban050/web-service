#  Ejemplo Fundamental de un Web Service REST en Java

Este proyecto demuestra **de forma básica y didáctica** cómo funciona la comunicación entre un **proveedor de servicio (servidor)** y un **consumidor de servicio (cliente)** utilizando los principios de la **arquitectura REST** en Java, sin frameworks adicionales.

---

## Concepto General

Un **servicio web** permite la comunicación entre aplicaciones a través de **Internet** usando **protocolos estándar (HTTP)**.  
En el caso de **REST (Representational State Transfer)**, la información se intercambia en formato **JSON** mediante operaciones **HTTP** como `GET`, `POST`, `PUT`, o `DELETE`.

Este ejercicio muestra **la esencia** de esa comunicación:

| Rol | Representado por | Función |
|------|------------------|----------|
|  **Proveedor de servicio** | `RestServer.java` | Expone un endpoint REST que responde a solicitudes HTTP. |
|  **Consumidor de servicio** | `RestClient.java` | Envía una petición HTTP al servidor y muestra la respuesta. |
|  **Internet (simulado)** | Canal HTTP local (`localhost:8000`) | Medio de comunicación entre cliente y servidor. |

---

## Estructura del Proyecto
rest-example/
├── RestServer.java # Proveedor del servicio REST
└── RestClient.java # Consumidor del servicio REST

---

## Proveedor del Servicio (`RestServer.java`)

El archivo `RestServer.java` crea un **servidor HTTP embebido** en el puerto `8000` utilizando la clase nativa `HttpServer` de Java.

- Define un endpoint `/saludo`.
- Responde a solicitudes **GET** con un mensaje JSON.
- Usa `Content-Type: application/json` para cumplir con los estándares REST.

### Ejemplo de respuesta JSON:
```json
{
  "mensaje": "Hola desde el servidor REST!"
}
```
Consumidor del Servicio (RestClient.java)

El archivo RestClient.java actúa como cliente REST:

Envía una petición HTTP GET al endpoint /saludo.

Recibe y muestra la respuesta JSON.

Simula cómo otra aplicación podría consumir este servicio web.


### Flujo de Comunicación:
[RestClient] --(HTTP GET /saludo)--> [RestServer]
↑                                     ↓
└------- JSON {"mensaje": "..."} ------┘

El cliente REST envía una solicitud GET al servidor.

El servidor REST procesa la petición y genera una respuesta en formato JSON.

El cliente interpreta la respuesta y la muestra en consola.