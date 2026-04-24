package com.smartcampus.resources;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

@Path("/")
public class DiscoveryResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDiscovery() {

        Map<String, Object> responseData = new HashMap<>();

        // Core metadata
        responseData.put("apiVersion", "1.0");
        responseData.put("adminContact", "w2120581@student.westminster.ac.uk");
        responseData.put("documentation", "https://smartcampus.com");

        // Resource metadata container
        Map<String, Object> resources = new HashMap<>();

        // Rooms metadata
        Map<String, Object> rooms = new HashMap<>();
        rooms.put("href", "/api/v1/rooms");
        rooms.put("methods", Arrays.asList("GET", "POST", "DELETE"));
        rooms.put("description", "Manage campus rooms.");
        resources.put("rooms", rooms);

        // Sensors metadata
        Map<String, Object> sensors = new HashMap<>();
        sensors.put("href", "/api/v1/sensors");
        sensors.put("methods", Arrays.asList("GET", "POST"));
        sensors.put("description", "Register and retrieve sensors.");
        resources.put("sensors", sensors);

        // Sensor readings metadata
        Map<String, Object> readings = new HashMap<>();
        readings.put("href", "/api/v1/sensors/{sensorId}/readings");
        readings.put("methods", Arrays.asList("GET", "POST"));
        readings.put("description", "Access sensor readings for a specific sensor.");
        resources.put("sensorReadings", readings);

        // Attach resources
        responseData.put("resources", resources);

        // Return response
        return Response.ok(responseData).build();
    }
}