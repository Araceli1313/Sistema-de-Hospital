package com.aasencio.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {
    // Nombre del persistence-unit que pusiste en persistence.xml
    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("JPAJoinsLabPU");

    // Método para obtener un EntityManager
    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
