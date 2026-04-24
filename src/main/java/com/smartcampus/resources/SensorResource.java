package com.smartcampus.resources;

import com.smartcampus.exception.LinkedResourceNotFoundException;
import com.smartcampus.exception.ResourceNotFoundException;
import com.smartcampus.model.Sensor;
import com.smartcampus.model.Room;
import com.smartcampus.repository.DataStore;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.Collection;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@Path("/sensors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SensorResource {

    @GET
    public Response getSensors(@QueryParam("type") String type) {
        Collection<Sensor> allSensors = DataStore.sensors.values();

        if (type == null || type.isEmpty()) {
            return Response.status(Response.Status.OK)
                    .entity(allSensors)
                    .build();
        }

        List<Sensor> filteredSensors = new ArrayList<>();
        for (Sensor s : allSensors) {
            if (s.getType() != null && s.getType().equalsIgnoreCase(type)) {
                filteredSensors.add(s);
            }
        }
        return Response.status(Response.Status.OK)
                .entity(filteredSensors)
                .build();
    }

    @POST
    public Response registerSensor(Sensor sensor) {
       
        Room targetRoom = DataStore.rooms.get(sensor.getRoomId());
        if (targetRoom == null) {
            throw new LinkedResourceNotFoundException("Room ID [" + sensor.getRoomId() + "] does not exist.");
        }

        
        if (DataStore.sensors.containsKey(sensor.getId())) {
            Map<String, Object> error = new HashMap<>();
            error.put("status", 409);
            error.put("error", "Conflict");
            error.put("message", "Sensor ID [" + sensor.getId() + "] is already registered.");

            return Response.status(Response.Status.CONFLICT).entity(error).build();
        }

       
        DataStore.sensors.put(sensor.getId(), sensor);
        targetRoom.getSensorIds().add(sensor.getId());

        return Response.created(
                javax.ws.rs.core.UriBuilder
                        .fromPath("/api/v1/sensors/{id}")
                        .build(sensor.getId())
        )
                .entity(sensor)
                .build();
    }

    @GET
    @Path("/{sensorId}")
    public Response getSensorById(@PathParam("sensorId") String sensorId) {
        Sensor sensor = DataStore.sensors.get(sensorId);

        if (sensor == null) {
            
            throw new ResourceNotFoundException(
                    "Sensor [" + sensorId + "] was not found in the campus registry."
            );
        }

        return Response.status(Response.Status.OK)
                .entity(sensor)
                .build();
    }

    @Path("/{sensorId}/readings")
    public SensorReadingResource getReadingResource(@PathParam("sensorId") String sensorId) {
        return new SensorReadingResource(sensorId);
    }
}
