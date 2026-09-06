package com.juntralala.relationship;

import com.juntralala.entity.Category;
import com.juntralala.entity.Product;
import com.juntralala.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ManyToManyTest {

    private EntityManager em;

    @BeforeEach
    public void setUp() {
        em = JpaUtil.getEntityManagerFactory().createEntityManager();
        em.getTransaction().begin();
        var cb = em.getCriteriaBuilder();
        var cq = cb.createQuery(Category.class);
        var root = cq.from(Category.class);
        cq.where(cb.equal(root.get("name"), "Elektronik"));

        TypedQuery<Category> query = em.createQuery(cq);

        try {
            Category category = query.getSingleResult();
        } catch (NoResultException e) {
            var category = new Category();
            category.setName("Elektronik");
            em.persist(category);
        }
        em.getTransaction().commit();
    }

    @AfterEach
    public void setDown() {
        em.close();
    }

    @Test
    public void insertion() throws NoResultException {
        em.getTransaction().begin();
        var categoryTypedQuery = em.createQuery("SELECT c FROM Category c WHERE c.name = :name", Category.class);
        categoryTypedQuery.setParameter("name", "Elektronik");
        var category = categoryTypedQuery.getSingleResult();

        var product = new Product();
        product.setName("Laptop");
        product.getCategories().add(category);

        em.persist(product);
        em.getTransaction().commit();
    }

}
