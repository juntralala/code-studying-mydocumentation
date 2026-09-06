package com.juntralala;

import com.juntralala.entity.Animal;
import com.juntralala.util.JpaUtil;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SoftDeleteTest {

    private EntityManager em;

    @BeforeEach
    public void setup() {
        em = JpaUtil.getEntityManagerFactory().createEntityManager();
    }

    @AfterEach
    public void setdown() {
        em.close();
    }

    // sayangnya nggak ada cara buat query data yang disoft delete kecuali dengan native query atau dengan mapping kedua yang readonly dan tidak mengaktifkan softdelete
    @Test
    public void softDelete() {
        em.getTransaction().begin();
        Animal animal = new Animal();
        animal.setName("Kucing");
        em.persist(animal);

        em.remove(animal);

        em.getTransaction().commit();
    }

}
