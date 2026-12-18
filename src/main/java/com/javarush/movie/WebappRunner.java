package com.javarush.movie;

import com.javarush.movie.common.DIContainer;
import com.javarush.movie.config.DatabaseConfig;
import com.javarush.movie.config.WebConfig;
import com.javarush.movie.controller.ScenarioRunner;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import javax.sql.DataSource;

@WebListener
public class WebappRunner implements ServletContextListener {
    private DIContainer container;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            container = new DIContainer();
            container.scanFrom(WebappRunner.class);

            DatabaseConfig databaseConfig = container.getBean(DatabaseConfig.class);
            DataSource dataSource = container.getBean(DataSource.class);
            databaseConfig.runMigrations(dataSource);

            WebConfig webConfig = container.getBean(WebConfig.class);
            ServletContext servletContext = sce.getServletContext();
            webConfig.registerServlets(container, servletContext);

            ScenarioRunner runner = container.getBean(ScenarioRunner.class);
            runner.runPipeline();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        try {
            container.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
