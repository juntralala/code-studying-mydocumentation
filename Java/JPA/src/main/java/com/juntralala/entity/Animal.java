package com.juntralala.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SoftDelete;
import org.hibernate.annotations.SoftDeleteType;

import static jakarta.persistence.GenerationType.IDENTITY;

/* hibernate sebelum versi 6.3
 @SQLDelete(sql = "UPDATE users SET deleted = true WHERE id = ?")
 @Where(clause = "deleted = false")
 --
 @Where sudah deprecated, penggantinya @SQLRestriction
 */

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "animals")
@SoftDelete(columnName = "deleted", strategy = SoftDeleteType.DELETED)
public class Animal {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;

    private String name;

//    private Boolean deleted;
}
