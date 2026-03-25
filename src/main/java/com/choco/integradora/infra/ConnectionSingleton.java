package com.choco.integradora.infra;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.HashMap;
import java.util.Map;

public final class ConnectionSingleton {

    private static final EntityManagerFactory emf = buildEntityManagerFactory();

    private ConnectionSingleton() {
    }

    private static EntityManagerFactory buildEntityManagerFactory() {
        try {
            Map<String, Object> props = new HashMap<>();

            props.put("jakarta.persistence.jdbc.driver", "org.sqlite.JDBC");
            props.put("jakarta.persistence.jdbc.url", "jdbc:sqlite:integradora.db");
            props.put("hibernate.dialect", "org.hibernate.community.dialect.SQLiteDialect");

            props.put("hibernate.hbm2ddl.auto", "update");

            props.put("hibernate.show_sql", "true");
            props.put("hibernate.format_sql", "true");

            return Persistence.createEntityManagerFactory("Integradora-PU", props);
        } catch (Exception ex) {
            throw new RuntimeException("Erro ao criar EntityManagerFactory", ex);
        }
    }

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public static void closeFactory() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}