package com.loanmanagement.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

public final class JpaUtil {

    private static EntityManagerFactory emf;

    private JpaUtil() { }

    /** Creates the factory lazily; defaults to XAMPP MySQL (root / empty password) if env vars are not set. */
    public static synchronized EntityManagerFactory getEntityManagerFactory() {
        if (emf == null || !emf.isOpen()) {
            Map<String, Object> props = new HashMap<>();
            String user = System.getenv("DB_USER");
            props.put("jakarta.persistence.jdbc.user", (user != null && !user.isBlank()) ? user : "root");

            String password = System.getenv("DB_PASSWORD");
            props.put("jakarta.persistence.jdbc.password", password != null ? password : "");

            String url = System.getenv("DB_URL");
            if (url != null && !url.isBlank()) {
                props.put("jakarta.persistence.jdbc.url", url);
            }
            emf = Persistence.createEntityManagerFactory("loanPU", props);
        }
        return emf;
    }

    public static EntityManager createEntityManager() {
        return getEntityManagerFactory().createEntityManager();
    }

    public static synchronized void shutdown() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
        emf = null;
    }
}
