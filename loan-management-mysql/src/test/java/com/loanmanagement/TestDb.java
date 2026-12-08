package com.loanmanagement;

import com.loanmanagement.config.JpaUtil;
import jakarta.persistence.EntityManager;

/** Test helper: empties the tables, but only ever on a *_test database. */
public final class TestDb {

    private TestDb() { }

    public static void clean() {
        String url = System.getenv("DB_URL");
        if (url == null || !url.contains("_test")) {
            throw new IllegalStateException(
                    "Refusing to clean a database that is not a *_test database: " + url);
        }
        EntityManager em = JpaUtil.createEntityManager();
        try {
            em.getTransaction().begin();
            em.createNativeQuery("SET FOREIGN_KEY_CHECKS = 0").executeUpdate();
            em.createNativeQuery("TRUNCATE TABLE payments").executeUpdate();
            em.createNativeQuery("TRUNCATE TABLE loans").executeUpdate();
            em.createNativeQuery("TRUNCATE TABLE clients").executeUpdate();
            em.createNativeQuery("SET FOREIGN_KEY_CHECKS = 1").executeUpdate();
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}
