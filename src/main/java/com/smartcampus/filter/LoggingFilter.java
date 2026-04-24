/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartcampus.filter;

import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.container.ContainerResponseFilter;
import javax.ws.rs.ext.Provider;

import java.io.IOException;
import java.util.logging.Logger;

@Provider
public class LoggingFilter
        implements ContainerRequestFilter,
                   ContainerResponseFilter {

    private static final Logger logger =
            Logger.getLogger(LoggingFilter.class.getName());

    // Logs every incoming request
    @Override
    public void filter(ContainerRequestContext requestContext)
            throws IOException {
        System.out.println("LOGGING FILTER TRIGGERED");

        String method = requestContext.getMethod();

        String uri =
                requestContext.getUriInfo().getAbsolutePath().toString();

        logger.info(
                "Incoming Request: "
                + method
                + " "
                + uri
        );
    }

    // Logs every outgoing response
    @Override
    public void filter(
            ContainerRequestContext requestContext,
            ContainerResponseContext responseContext)
            throws IOException {

        int status =
                responseContext.getStatus();

        logger.info(
                "Outgoing Response Status: "
                + status
        );
    }
}