/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartcampus.exception;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import java.util.HashMap;
import java.util.Map;

@Provider
public class LinkedResourceNotFoundMapper implements ExceptionMapper<LinkedResourceNotFoundException> {

    @Override
    public Response toResponse(LinkedResourceNotFoundException exception) {
        Map<String, Object> errorDetails = new HashMap<>();
        errorDetails.put("error", "Unprocessable Entity");
        errorDetails.put("status", 422);
        errorDetails.put("message", exception.getMessage());
        

        return Response.status(422) 
                       .entity(errorDetails)
                       .type(MediaType.APPLICATION_JSON)
                       .build();
    }
}
