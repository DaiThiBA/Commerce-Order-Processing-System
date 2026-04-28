package com.example.promotion_service.consumer.dto;

import com.example.promotion_service.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLRestriction;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "order_id")
    private String orderId;

    @Column(name = "product_id")
    private String productId;

    @Column(name = "price")
    private Integer price;

    @Column(name = "quantity")
    private Integer quantity;
}


//quantity int not null,
//is_deleted tinyint(1) default 0 null,
//created_date timestamp(6) null,
//created_by varchar(255) null,
//last_modified_date timestamp(6) null,
//last_modified_by varchar(255) null,
//constraint fk_order_items_order
//foreign key (order_id) references orders (id)
//        );