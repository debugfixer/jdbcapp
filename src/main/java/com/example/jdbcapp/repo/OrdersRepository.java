package com.example.jdbcapp.repo;

import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class OrdersRepository {

    private final NamedParameterJdbcTemplate jdbc;
    private final String findProductsSql;

    public OrdersRepository(NamedParameterJdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.findProductsSql = read("queries/find_products_by_customer_name.sql");
    }

    public List<String> getProductNames(String name) {
        return jdbc.queryForList(findProductsSql, Map.of("name", name), String.class);
    }

    private static String read(String scriptFileName) {
        try (InputStream is = new ClassPathResource(scriptFileName).getInputStream();
             BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
            return br.lines().collect(Collectors.joining("\n"));
        } catch (IOException e) {
            throw new RuntimeException("Failed to read SQL script: " + scriptFileName, e);
        }
    }
}
