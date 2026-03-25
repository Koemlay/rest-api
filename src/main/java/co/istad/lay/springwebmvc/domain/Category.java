package co.istad.lay.springwebmvc.domain;

// Make class to be POJO (Plain Old Java Object)

import jakarta.persistence.*;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
// Make class to be JPA Entity
@Entity
@Table(name = "category")
public class Category {
    @Id
    private String id;
    @Column (length = 50, unique = true, nullable = false)
    private String name;

    @OneToMany(mappedBy = "category")
    private List<Product> products;

}
