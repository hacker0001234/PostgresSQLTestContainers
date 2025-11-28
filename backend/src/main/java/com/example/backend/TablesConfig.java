package com.example.backend;

import jakarta.annotation.PostConstruct;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Component;

@Component
public class TablesConfig {


    private final DatabaseClient databaseClient;

    public TablesConfig(DatabaseClient databaseClient) {
        this.databaseClient = databaseClient;
    }

    @PostConstruct
    public void init(){
        System.out.println("---------------------- success ----------------------");
        databaseClient.sql("CREATE TABLE IF NOT EXISTS names ( id SERIAL PRIMARY KEY, name VARCHAR(100) NOT NULL )")
                .then()
                .subscribe();
    }

}
