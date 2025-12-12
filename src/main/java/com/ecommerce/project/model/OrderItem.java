package com.ecommerce.project.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// 1주문에는 그안에 품목이 해당 으리고 이 클래스틑 해당품목을 보여줌
@Entity
@Data
@Table(name = "order_items")
@AllArgsConstructor
@NoArgsConstructor
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderItemId;

    // many order items can have same prod. which means many ppl in the world can order the same prod
    @ManyToOne
//    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne
//    @JoinColumn(name = "order_id")
    private Order order;

    private Integer quantity;
    private double discount;
    private double orderedProductPrice;
}
