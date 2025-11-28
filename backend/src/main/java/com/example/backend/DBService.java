package com.example.backend;

import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class DBService {


    private final DatabaseClient databaseClient;

    public DBService(DatabaseClient databaseClient) {
        this.databaseClient = databaseClient;
    }

    public Mono<Boolean> addName(String name){
        return databaseClient.sql("INSERT INTO names (name) VALUES ($1)")
                .bind(0, name)
                .fetch()
                .rowsUpdated()
                .map(rows -> rows > 0);
    }

    public Mono<String> getNameById(int id){
        return databaseClient.sql("SELECT name FROM names WHERE id = $1")
                .bind(0, id)
                .map(row -> row.get("name", String.class))
                .one();
    }
}
