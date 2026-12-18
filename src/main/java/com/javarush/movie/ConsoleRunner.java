package com.javarush.movie;

import com.javarush.movie.common.DIContainer;
import com.javarush.movie.config.DatabaseConfig;
import com.javarush.movie.controller.ScenarioRunner;

import javax.sql.DataSource;

public class ConsoleRunner {
    private static final DIContainer container = new DIContainer();

    public static void main(String[] args) throws Exception {
        container.scanFrom(ConsoleRunner.class);

        DatabaseConfig databaseConfig = container.getBean(DatabaseConfig.class);
        DataSource dataSource = container.getBean(DataSource.class);
        databaseConfig.runMigrations(dataSource);

        ScenarioRunner runner = container.getBean(ScenarioRunner.class);
        runner.runPipeline();
        container.close();
    }
}
