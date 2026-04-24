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

In JAX-RS, the default lifecycle of a resource class is per-request. In a request-scoped lifecycle, a new instance of the resource class is created for each incoming HTTP request, each request is handled independently using a fresh object instance , whereas in a singleton lifecycle, a single shared instance handles all requests throughout the application's lifetime.
Because resource instances are short-lived, any data stored in instance variables would be lost immediately after the request is processed. This architectural decision forced the use of a static u maps and lists, the data persists in the application's memory regardless of how many resource instances are created and destroyed. 
Since multiple threads access the static DataStore simultaneously, there is a significant risk of race conditions , where two threads attempt to modify the same map at the exact same time. This could lead to inconsistent data, lost updates, or application errors.
To manage this risk, when using shared collections, synchronization blocks may be used to ensure safe access to shared data. Utilizing ConcurrentHashMap instead of a standard HashMap provides thread-safety at the collection level. This allows multiple threads to read and write to the data structure concurrently without the performance bottleneck of locking the entire map.Another approach is using locks (e.g., ReentrantLock) to manage access to shared resources. These methods help prevent race conditions and ensure data consistency when multiple requests modify data simultaneously. 

### Question 2
Hypermedia (HATEOAS) is considered a hallmark of advanced RESTful design because it turns a static API into a self-documenting system. By including navigation links directly in JSON responses, the server shows the client what actions are available at that moment. This idea of “discoverability” means the API can explain its own capabilities, so developers do not have to depend heavily on separate external documentation.


Benefits over Static Documentation
Dynamic Discovery: Client developers only need to know one starting point, known as the "Entry Point" or Discovery URL. From there, they can navigate through the entire system using the links provided in responses, similar to how users move between pages on a website using hyperlinks.
Resilience to Change: Static documentation can quickly become outdated when the API changes. In contrast, HATEOAS links are generated by the server in real time. If the URI structure changes, the client can still work correctly by following the updated links, which reduces maintenance work.
Reduced Hardcoding: This approach removes the need for developers to hardcode fixed URLs into their applications. Because the client relies on links from the server instead of predefined paths, the system becomes more flexible, reliable, and easier to integrate with other systems

## Part 2: Room Management

### Question 3
When returning a list of rooms, developers can choose to return either only the room IDs or the full room objects. Each option has different implications for network bandwidth and client-side processing.
Returning only IDs reduces the amount of data sent over the network. Smaller responses use less bandwidth and are transmitted faster, which improves performance, especially when dealing with large collections of data. However, the client will need to make additional requests to retrieve the details for each room. This increases the number of network calls and can slow down the overall process.
Returning full room objects provides all the necessary information in a single response. This reduces the need for additional requests and simplifies the client-side logic because the data is immediately available. However, it increases the size of the response and consumes more bandwidth, especially if the dataset is large.
This demonstrates a clear trade-off between minimizing payload overhead and reducing the number of network requests, requiring developers to choose the most efficient approach based on system requirements.

### Question 4
Yes, the DELETE operation is idempotent in this implementation because repeating the same DELETE request results in the same final system state, even if the HTTP response code differs between calls.
In this system, rooms are stored in an in-memory data structure such as a HashMap. When a client sends a DELETE request, the server first checks whether the room exists. If found, it is removed and the server returns HTTP 200 OK (or 204 No Content). If the same DELETE request is sent again, the room no longer exists, so the server returns HTTP 404 Not Found.
This distinction is important because idempotency is defined in terms of server state, not response codes. An idempotent method's intended effect on the server is the same whether it is applied once or multiple times. The room remains deleted after both calls, meaning no additional modification occurs, so the operation is idempotent even though the response code changes.
However, the system must also enforce business rules and maintain referential integrity. A DELETE request must be blocked when the target room still has active sensors registered to it. Allowing deletion in this case would create orphaned sensor records that reference a room that no longer exists. In such a scenario, the server returns HTTP 409 Conflict with a structured JSON error response explaining that the room cannot be deleted while sensors are still associated with it. The client must first remove or reassign all sensors before the deletion can proceed.
This two-stage validation process  existence validation followed by dependency validation ensures both idempotent behaviour and data integrity across the system.

## Part 3: Sensors & Filtering

### Question 5
The @Consumes annotation specifies the media type that a resource method can accept from a client request. For example, when a method is annotated with @Consumes(MediaType.APPLICATION_JSON), the server expects the request body to be in JSON format.
In standard JAX-RS, when a client sends a request with a mismatched Content-Type (e.g. text/plain instead of application/json), the runtime cannot match a resource method via @Consumes, and it should return an HTTP 415 Unsupported Media Type response. This is the correct and expected behaviour defined by JAX-RS itself. However, in this specific implementation, a global ExceptionMapper<Throwable> is registered as a catch-all safety net. Because this mapper intercepts all unhandled exceptions before the standard 415 can propagate, the server returns a standardized HTTP 500 Internal Server Error response instead of exposing internal details.
This mechanism ensures that invalid data formats are handled safely and consistently, improving system reliability and security.

### Question 6
The query parameter approach is generally considered superior for filtering collections because it provides greater flexibility and follows REST design conventions. Query parameters are specifically intended for filtering, searching, and sorting data within a collection, whereas path parameters are mainly used to identify a specific resource. This means query parameters support dynamic filtering of data, while path parameters represent fixed resource locations.
Query parameters improve readability because the purpose of the request is clear from the URL. They also provide flexibility because they are optional and order-independent. For example, a client can request GET /api/v1/sensors?type=CO2 to filter sensors by type. In contrast, using path parameters would require a rigid structure such as GET /api/v1/sensors/type/CO2, where the order and position of values must be predefined, making the URL harder to manage as more filters are added.
Query parameters also support scalability because new filters can be introduced without changing the base endpoint. In comparison, using path parameters would often require creating new URL patterns or endpoints when additional filtering criteria are added. This makes query parameters easier to maintain and more adaptable as the system grows.

## Part 4: Sub-Resources

### Question 7
The Sub-Resource Locator pattern provides important architectural benefits by allowing nested resources to be handled by separate resource classes instead of defining every nested path in one large controller. In the Smart Campus API, the RoomResource delegates sub-resource requests, such as those related to sensors, to a dedicated SensorResource class. This delegation supports separation of concerns and keeps the API structure organized as the system grows.
Deeply nested paths, such as sensors/{id}/readings/{rid}, can make a controller very large and difficult to manage if all endpoints are implemented in a single class. By delegating logic to separate resource classes, each class focuses on a specific responsibility. For example, RoomResource manages room-related operations, while the sub-resource class handles sensor-related logic. This modular structure makes the code easier to understand, test, and maintain.
Delegating logic also reduces tight coupling between components. If the sensor functionality changes, updates can be made within SensorResource without affecting the room management logic. This helps manage complexity in large APIs because new resources can be added as independent classes rather than expanding one massive controller. In contrast, defining every nested path in a single controller would lead to complex, tightly coupled code that is harder to debug and extend.
From a technical perspective, the sub-resource locator method (for example, getSensorResource()) does not include an HTTP method annotation. Instead, the JAX-RS runtime determines the correct method based on the remaining URI path. This approach simplifies routing logic and avoids hardcoding many nested paths into one class, resulting in a cleaner and more scalable API design. 

## Part 5: Error Handling & Logging

### Question 8
HTTP 422 (Unprocessable Entity) is more semantically accurate than 404 (Not Found) when a request contains a missing reference within a valid JSON payload because it distinguishes between a missing resource and invalid data inside a correctly structured request.
A 404 Not Found status typically indicates that the requested resource or URL does not exist on the server. For example, if a client sends a request such as GET /api/v1/rooms/999 and that room does not exist, the server returns 404 because the resource itself cannot be located.
However, when a client sends valid JSON data to an existing endpoint but includes a reference to a resource that does not exist, such as a roomId that is not present in the system, the server understands the request but cannot process it due to invalid data. In this situation, returning HTTP 422 Unprocessable Entity is more appropriate because it indicates a validation or business rule failure rather than a missing resource.
Using HTTP 422 improves clarity for the client because it confirms that the request was received and understood, but the data violated system constraints. Therefore, HTTP 422 provides a more precise and meaningful response than 404 when dealing with missing references inside valid JSON payload.

### Question 9
Exposing internal Java stack traces to API consumers creates cybersecurity risks because stack traces reveal detailed information about the internal structure of the application. This information can help attackers understand how the system works and identify potential weaknesses.
An attacker could gather specific information such as class names, method names, package structures, file paths, and details about the server environment or libraries being used.Stack traces may also expose absolute file system paths and specific library version numbers, which attackers can use to identify known vulnerabilities associated with those components. Stack traces may also reveal API endpoints, or configuration settings, which can provide clues about how the system processes requests.Stack traces can also reveal the sequence of method calls and application logic, allowing attackers to understand how requests are processed and identify weaknesses in validation or authorization logic.
With this information, attackers can perform targeted attacks, such as exploiting known vulnerabilities in specific libraries, identifying entry points for injection attacks, or attempting unauthorized access to system components. Therefore, exposing stack traces increases the risk of information leakage and system compromise.
To reduce these risks, applications should use proper exception handling mechanisms, such as a global exception handler, to return generic error messages instead of detailed stack traces. 

### Question 10
Using JAX-RS filters such as ContainerRequestFilter and ContainerResponseFilter for logging is more effective than placing Logger.info() statements inside individual resource methods because filters provide a centralized way to handle logging across the entire API.
Filters provide a single point of entry and exit for all API traffic, which follows the DRY (Don't Repeat Yourself) principle. Instead of duplicating logging code across dozens of resource methods, the logic is maintained in one class, and  if logging behaviour needs to change, developers only need to update the filter rather than modifying multiple classes.
Logging is also a cross-cutting concern that is independent of core business logic. By handling it in filters, resource methods stay clean and focused purely on processing data and returning responses. This means infrastructure changes do not require modifications to the business layer.
Manual logging can also be unreliable and  developers might forget to add logging statements to new methods or use inconsistent formats. Filters automatically intercept every request and response, ensuring consistent observability across the entire API, which is critical for auditing, debugging, and monitoring in a production environment.
Finally, as the Smart Campus API grows to include more resources, the existing filter will automatically handle logging for those new endpoints without any additional code whereas manual logging would require continuous duplication for every new method added.







---

## Author

**Student Name:** Yenulka De Silva
**Course:** Client-Server Architectures
**Module Code:** 5COSC022W
