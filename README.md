# Sistema de Pedidos en Línea

## Descripción

Este proyecto implementa una arquitectura de microservicios para la gestión de pedidos de un restaurante utilizando Spring Boot.

La aplicación está compuesta por tres microservicios:

- *Menu Service:* Administración del menú del restaurante.
- *Order Service:* Gestión de pedidos.
- *API Gateway:* Punto de entrada para acceder a los servicios.

Además, se implementa comunicación síncrona mediante *RestClient* y comunicación asíncrona mediante *Apache Kafka*.

---

# Tecnologías utilizadas

- Java 21
- Spring Boot 4.1.0
- Spring Data JPA
- H2 Database
- Spring Validation
- RestClient
- Spring Kafka
- Spring Cloud Gateway MVC
- Springdoc OpenAPI (Swagger)
- Apache Kafka
- Apache Zookeeper
- Docker
- Docker Compose
- Maven

---

# Arquitectura


                Cliente
                    |
                    |
             API Gateway (8080)
              /               \
             /                 \
            /                   \
 Menu Service (8081)      Order Service (8082)
                                  |
                                  |
                            RestClient
                                  |
                                  |
                          Menu Service
                                  |
                                  |
                               Kafka
                                  |
                                  |
                           restaurant-events
                                  |
                                  |
                           Menu Service


---

# Microservicios

## Menu Service

Puerto:


8081


Endpoints:

| Método | Endpoint | Descripción |
|---------|----------|-------------|
| POST | /api/menu | Registrar platillo |
| GET | /api/menu | Listar todos |
| GET | /api/menu/available | Listar disponibles |
| GET | /api/menu/{id} | Buscar por ID |
| PUT | /api/menu/{id} | Actualizar platillo |

---

## Order Service

Puerto:


8082


Endpoints:

| Método | Endpoint | Descripción |
|---------|----------|-------------|
| POST | /api/orders | Crear pedido |
| GET | /api/orders | Listar pedidos |
| GET | /api/orders/{id} | Buscar pedido |
| PUT | /api/orders/{id}/status | Actualizar estado |

---

## API Gateway

Puerto:


8080


Rutas:


/api/menu/**



/api/orders/**


---

# Comunicación entre microservicios

## Comunicación síncrona

Order Service utiliza *RestClient* para consultar Menu Service antes de registrar un pedido.

Se verifica:

- existencia del platillo
- disponibilidad
- precio

Con esta información se calcula automáticamente el total del pedido.

---

## Comunicación asíncrona

Después de registrar un pedido:

Order Service publica un evento en Kafka.

Topic:


restaurant-events


Menu Service consume dicho evento e imprime en consola el pedido recibido, simulando la notificación a cocina.

---

# Base de datos

Cada microservicio utiliza una base de datos H2 en memoria.

---

# Swagger

## Menu Service


http://localhost:8081/swagger-ui/index.html


## Order Service


http://localhost:8082/swagger-ui/index.html


---

# Ejecución

## Ejecutar los servicios

1. Iniciar Zookeeper.
2. Iniciar Kafka.
3. Ejecutar Menu Service.
4. Ejecutar Order Service.
5. Ejecutar API Gateway.

---

# Docker

Levantar los contenedores:

bash
docker compose up -d


Detener:

bash
docker compose down


---

# Ejemplos

## Crear un platillo

POST


/api/menu


json
{
  "nombre": "Pizza",
  "descripcion": "Pizza familiar",
  "precio": 250,
  "categoria": "PLATO_FUERTE",
  "disponible": true
}


---

## Crear un pedido

POST


/api/orders


json
{
  "menuItemId": 1,
  "nombreCliente": "Juan Pérez",
  "cantidad": 2
}

