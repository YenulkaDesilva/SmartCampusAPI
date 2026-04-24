# Smart Campus API — RESTful Web Service

---

## API Overview

The **SmartCampus API** is a RESTful web service developed using **Java**, **JAX-RS**, and the **Jersey framework** to manage campus resources such as rooms, sensors, and sensor readings.

It follows RESTful design principles such as:

* Stateless communication
* Resource-based URIs
* Appropriate HTTP status codes

---

## Supported HTTP Methods

The API supports standard HTTP methods, including:

* **GET** – Retrieve resources
* **POST** – Create new resources
* **PUT** – Update existing resources
* **DELETE** – Remove resources

---

## Implemented Features

The API also implements:

* Filtering using query parameters
* Exception handling using custom `ExceptionMapper` classes
* Global error handling (**HTTP 500**)
* Logging using JAX-RS filters
* Resource relationships using sub-resource locators
* In-memory data storage using Java collections such as `HashMap` and `ArrayList`

---

## Technologies Used

* Java
* JAX-RS (Jersey)
* Apache Tomcat
* Maven
* Postman
* GitHub

---

## Project Structure

```
com.smartcampus
│
├── configuration
│   └── RestApplication.java
│
├── resources
│   ├── DiscoveryResource.java
│   ├── SensorResource.java
│   ├── SensorReadingResource.java
│   └── SensorRoomResource.java
│
├── exception
│   ├── GlobalExceptionMapper.java
│   │
│   ├── ResourceNotFoundException.java
│   ├── ResourceNotFoundExceptionMapper.java
│   │
│   ├── LinkedResourceNotFoundException.java
│   ├── LinkedResourceNotFoundExceptionMapper.java
│   │
│   ├── RoomNotEmptyException.java
│   ├── RoomNotEmptyExceptionMapper.java
│   │
│   ├── SensorUnavailableException.java
│   └── SensorUnavailableExceptionMapper.java
│
├── filter
│   └── LoggingFilter.java
│
├── model
│   ├── Room.java
│   ├── Sensor.java
│   └── SensorReading.java
│
├── repository
│   └── DataStore.java
```

---

## How to Build and Run the Application

1. Open the project in your IDE (**NetBeans** or **IntelliJ**) using
   **File → Open Project**

2. Ensure **Apache Tomcat** is configured as the application server

3. Right-click the project
   **SmartCampusAPI-1.0-SNAPSHOT**

4. Select:

Clean and Build

5. Right-click again and select:

Run

6. Wait for Tomcat to start

7. Open a browser or Postman to access the API

---

## Base URL

```
http://localhost:8080/api/v1/
```

---

## API Endpoints

| Method | Endpoint                      | Description                   |
| ------ | ----------------------------- | ----------------------------- |
| GET    | /api/v1/                      | Discovery endpoint            |
| GET    | /api/v1/rooms                 | Get all rooms                 |
| POST   | /api/v1/rooms                 | Create a new room             |
| GET    | /api/v1/rooms/{id}            | Get a specific room           |
| DELETE | /api/v1/rooms/{id}            | Delete a room                 |
| GET    | /api/v1/sensors               | Get all sensors               |
| GET    | /api/v1/sensors?type=CO2      | Filter sensors by type        |
| POST   | /api/v1/sensors               | Register a new sensor         |
| GET    | /api/v1/sensors/{id}          | Get a specific sensor         |
| GET    | /api/v1/sensors/{id}/readings | Get all readings for a sensor |
| POST   | /api/v1/sensors/{id}/readings | Add a new reading             |

---

# Sample curl Commands

---

## 1) Get all rooms

```
curl -X GET http://localhost:8080/api/v1/rooms
```

---

## 2) Create a room

```
curl -X POST http://localhost:8080/api/v1/rooms \
-H "Content-Type: application/json" \
-d "{\"id\":\"R1\",\"name\":\"Lab A\",\"capacity\":30}"
```

---

## 3) Get Room by ID

```
curl -X GET http://localhost:8080/api/v1/rooms/R1
```

---

## 4) Create a sensor

```
curl -X POST http://localhost:8080/api/v1/sensors \
-H "Content-Type: application/json" \
-d "{\"id\":\"S1\",\"type\":\"CO2\",\"roomId\":\"R1\"}"
```

---

## 5) Get sensor by ID

```
curl -X GET http://localhost:8080/api/v1/sensors/S1
```

---

## 6) Filter sensors by type

```
curl -X GET "http://localhost:8080/api/v1/sensors?type=CO2"
```

---

## 7) Get sensor readings

```
curl -X GET http://localhost:8080/api/v1/sensors/S1/readings
```

---

## 8) Create Sensor Reading

```
curl -X POST http://localhost:8080/api/v1/sensors/S1/readings \
-H "Content-Type: application/json" \
-d "{\"id\":\"RD1\",\"timestamp\":1713871800000,\"value\":23.5}"
```

---

## 9) Delete a room

```
curl -X DELETE http://localhost:8080/api/v1/rooms/R1
```

---

# Questions and Answers

---

## Part 1: Setup & Discovery

### Question 1

In JAX-RS, the default lifecycle of a resource class is **per-request**.
In a request-scoped lifecycle, a new instance of the resource class is created for each incoming HTTP request...



---

## Author

**Student Name:** Yenulka De Silva
**Course:** Client-Server Architectures
**Module Code:** 5COSC022W
