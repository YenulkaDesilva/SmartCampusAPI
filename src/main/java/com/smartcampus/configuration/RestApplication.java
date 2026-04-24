package com.smartcampus.configuration;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

import java.util.HashSet;
import java.util.Set;

// resources
import com.smartcampus.resources.DiscoveryResource;
import com.smartcampus.resources.SensorRoomResource;
import com.smartcampus.resources.SensorResource;
import com.smartcampus.resources.SensorReadingResource;

// filter
import com.smartcampus.filter.LoggingFilter;

// exception mappers
import com.smartcampus.exception.GlobalExceptionMapper;
import com.smartcampus.exception.ResourceNotFoundExceptionMapper;
import com.smartcampus.exception.RoomNotEmptyExceptionMapper;
import com.smartcampus.exception.SensorUnavailableExceptionMapper;
import com.smartcampus.exception.LinkedResourceNotFoundMapper;

@ApplicationPath("/api/v1")
public class RestApplication extends Application {

    @Override
    public Set<Class<?>> getClasses() {

        Set<Class<?>> classes = new HashSet<>();

        // resources
        classes.add(DiscoveryResource.class);
        classes.add(SensorRoomResource.class);
        classes.add(SensorResource.class);
        classes.add(SensorReadingResource.class);

        // filter
        classes.add(LoggingFilter.class);

        // exception mappers
        classes.add(GlobalExceptionMapper.class);
        classes.add(ResourceNotFoundExceptionMapper.class);
        classes.add(RoomNotEmptyExceptionMapper.class);
        classes.add(SensorUnavailableExceptionMapper.class);
        classes.add(LinkedResourceNotFoundMapper.class);

        return classes;
    }

    @Override
    public Set<Object> getSingletons() {

        Set<Object> singletons = new HashSet<>();

        singletons.add(new LoggingFilter());

        return singletons;
    }
}