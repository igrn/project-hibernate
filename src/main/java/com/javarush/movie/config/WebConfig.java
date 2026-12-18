package com.javarush.movie.config;

import com.javarush.movie.common.DIContainer;
import com.javarush.movie.common.annotation.Configuration;
import com.javarush.movie.common.annotation.Servlet;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServlet;

@Configuration
public class WebConfig {

    public void registerServlets(DIContainer container,
                                 ServletContext servletContext) {
        container.getBeanTypes()
                .filter(HttpServlet.class::isAssignableFrom)
                .filter(type -> type.isAnnotationPresent(Servlet.class))
                .map(container::getBean)
                .map(HttpServlet.class::cast)
                .forEach(servlet -> {
                    Class<?> type = servlet.getClass();
                    servletContext
                            .addServlet(type.getSimpleName(), servlet)
                            .addMapping(type.getAnnotation(Servlet.class).value());
                });
    }
}
