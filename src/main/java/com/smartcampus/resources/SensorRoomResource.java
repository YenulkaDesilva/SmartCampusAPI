package com.smartcampus.resources;

import com.smartcampus.exception.ResourceNotFoundException;
import com.smartcampus.model.Room;
import com.smartcampus.repository.DataStore;
import com.smartcampus.exception.RoomNotEmptyException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Path("/rooms")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SensorRoomResource {

    @GET
    public Collection<Room> getAllRooms() {
        return DataStore.rooms.values();
    }

    @POST
    public Response createRoom(Room room) {
        if (DataStore.rooms.containsKey(room.getId())) {
            
            Map<String, Object> error = new HashMap<>();
            error.put("status", 409);
            error.put("error", "Conflict");
            error.put("message", "Room with ID [" + room.getId() + "] already exists.");

            return Response.status(Response.Status.CONFLICT).entity(error).build();
        }

        DataStore.rooms.put(room.getId(), room);
        return Response
                .created(
                        javax.ws.rs.core.UriBuilder
                                .fromPath("/api/v1/rooms/{id}")
                                .build(room.getId())
                )
                .entity(room)
                .build();
    }

    @GET
    @Path("/{roomId}")
    public Response getRoomById(@PathParam("roomId") String roomId) {
        Room room = DataStore.rooms.get(roomId);

        if (room == null) {
           
            throw new ResourceNotFoundException(
                    "Room [" + roomId + "] not found."
            );
        }

        return Response.ok(room).build();
    }

    @DELETE
    @Path("/{roomId}")
    public Response deleteRoom(@PathParam("roomId") String roomId) {
        Room room = DataStore.rooms.get(roomId);

        if (room == null) {
            

            throw new ResourceNotFoundException(
                    "Deletion failed: Room [" + roomId + "] not found."
            );
        }

       
        if (room.getSensorIds() != null && !room.getSensorIds().isEmpty()) {
           
            throw new RoomNotEmptyException("Cannot delete Room [" + roomId + "]. This room is currently occupied by active hardware.");
        }

        DataStore.rooms.remove(roomId);

        
        Map<String, Object> success = new HashMap<>();
        success.put("status", 200);
        success.put("message", "Room [" + roomId + "] successfully deleted.");

        return Response.status(Response.Status.OK)
                .entity(success)
                .build();
    }
}
