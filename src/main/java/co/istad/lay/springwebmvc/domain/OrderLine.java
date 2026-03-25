package co.istad.lay.springwebmvc.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
// 2. Make class to be JPA Entity
@Entity
@Table( name = "order_lines" )
public class OrderLine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // associate mapping with order
    @ManyToOne
    private Order order;

    // associate mapping with product
    @ManyToOne
    private Product product;

    private Integer qty;
    private BigDecimal unitPrice;
    private Float discount;
}
