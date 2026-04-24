package com.smartcampus.resources;

import com.smartcampus.exception.ResourceNotFoundException;
import com.smartcampus.exception.SensorUnavailableException;
import com.smartcampus.model.Sensor;
import com.smartcampus.model.SensorReading;
import com.smartcampus.repository.DataStore;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;


@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SensorReadingResource {

    private String sensorId;

    public SensorReadingResource(String sensorId) {
        this.sensorId = sensorId;
    }

    @GET
    public Response getReadings() {
        if (!DataStore.sensors.containsKey(sensorId)) {
            throw new ResourceNotFoundException(
                    "Sensor [" + sensorId + "] not found."
            );
        }

        List<SensorReading> list = DataStore.readings.get(sensorId);
        if (list == null) {
            list = new ArrayList<>();
        }

        return Response.status(Response.Status.OK)
                .entity(list)
                .build();
    }

    @POST
    public Response addReading(SensorReading reading) {
        if (!DataStore.sensors.containsKey(sensorId)) {
            throw new ResourceNotFoundException(
                    "Sensor [" + sensorId + "] not found. Cannot add reading."
            );
        }

        Sensor sensor = DataStore.sensors.get(sensorId);

        
        if (sensor.getStatus() != null && sensor.getStatus().equalsIgnoreCase("MAINTENANCE")) {
            throw new SensorUnavailableException(
                    "Sensor [" + sensorId + "] is under maintenance and cannot accept readings."
            );
        }

        List<SensorReading> list = DataStore.readings.get(sensorId);
        if (list == null) {
            list = new ArrayList<>();
            DataStore.readings.put(sensorId, list);
        }

        list.add(reading);

       
        sensor.setCurrentValue(reading.getValue());

        return Response.status(Response.Status.CREATED).entity(reading).build();
    }
}
