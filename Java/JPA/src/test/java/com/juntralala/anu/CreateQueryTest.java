package com.juntralala.anu;

import com.juntralala.entity.Student;
import com.juntralala.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Random;

// createQuery() pake jpql

public class CreateQueryTest {

    @Test
    public void createQuery() {
        EntityManager entityManager = JpaUtil.getEntityManagerFactory().createEntityManager();
        var tx = entityManager.getTransaction();
        tx.begin();

        Query query = entityManager.createNativeQuery("INSERT INTO students(id,name,version) VALUES (?1, ?2, ?3)");
        query.setParameter(1, "A10-" + new Random().nextInt(1000));
        query.setParameter(2, "ozzon");
        query.setParameter(3, 0);
        int affected = query.executeUpdate();
        Assertions.assertEquals(1, affected);

        TypedQuery<Student> queryT = entityManager.createQuery("SELECT s FROM Student s", Student.class);
        List<Student> students = queryT.getResultList();

        Assertions.assertFalse(students.isEmpty());
        Student student = students.getFirst();
        Assertions.assertNotNull(student.getId());
        students.forEach((s) -> System.out.println("student id :" + s.getId()));

        query = entityManager.createQuery("SELECT s FROM Student s", Object[].class); // biarpun di tipekan array obj hasilnya tetap instance Student.class
        List<Object[]> studentsArr = query.getResultList();
        Object[] studentArr = studentsArr.getFirst();
        studentsArr.stream()
                .map(Arrays::toString)
                .forEach(System.out::println);
        Assertions.assertEquals(1, studentArr.length);
        Assertions.assertInstanceOf(Student.class, studentArr[0]);

        tx.commit();
        entityManager.close();
    }
}
