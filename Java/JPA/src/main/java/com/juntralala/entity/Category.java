package com.juntralala.entity;

import com.juntralala.eventlistener.UpdatedAtListener;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Calendar;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static jakarta.persistence.FetchType.LAZY;
import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
@Table(name = "categories")
@EntityListeners({
        UpdatedAtListener.class
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Category implements UpdatedAtAware {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;

    private String name;

    private String description;

    @Temporal(TemporalType.TIMESTAMP) // di spesikasi jpa 3.2 penggunaan Date, Calendar, annotasi Temporal, TemporalType dan MapKeyTemporal telah di deprecated
    @Column(name = "created_at")
    private Calendar createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToMany(fetch = LAZY)
    @JoinTable(
            name = "product_categories",
            joinColumns = @JoinColumn(name = "product_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "category_id", referencedColumnName = "id")
    )
    private Set<Product> products = new HashSet<>();
}
