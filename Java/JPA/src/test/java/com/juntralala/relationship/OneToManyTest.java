package com.juntralala.relationship;

import com.juntralala.entity.Post;
import com.juntralala.entity.User;
import com.juntralala.util.JpaUtil;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class OneToManyTest {

    private EntityManager em;

    @BeforeEach
    public void setup() {
        em = JpaUtil.getEntityManagerFactory().createEntityManager();
    }

    @AfterEach
    public void shutdown() {
        em.close();
    }

    @Test
    public void insert() {
        em.getTransaction().begin();
        User user = new User();
        user.setId("U2001");
        user.setName("Ruth");
        em.persist(user);

        Post post = new Post();
        post.setUser(user);
        post.setTitle("Ada anu");
        em.persist(post);

        em.getTransaction().commit();
    }

//    nggak bisa append ternyata, harus explisit em.persist(post)
//    @Test
//    public void append() {
//        em.getTransaction().begin();
//        User user = em.find(User.class, "U2001");
//
//        Post post = new Post();
//        post.setTitle("Kucing makan tepung");
//        user.getPosts().add(post);
//
//        em.getTransaction().commit();
//    }

    @Test
    public void getRelation() {
        em.getTransaction().begin();
        User user = em.find(User.class, "U2001");

        List<Post> posts = user.getPosts(); // harus di perhatikan saat manggil relasi, soalnya bakal ngambil semua posts
        posts.stream()
                .map(Post::getTitle)
                .forEach(System.out::println);
    }

    @Test
    public void remove() {
        em.getTransaction().begin();
        User user = em.find(User.class, "U2001");
        Post post = user.getPosts().removeFirst(); // harus buang referensinya dulu dari users, kalo nggak error
        em.remove(post);  // harus explisit ngilangin dari persistent

        em.getTransaction().commit();
    }

}
