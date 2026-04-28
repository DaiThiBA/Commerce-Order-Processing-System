package com.be.dtn_2508_product_service.consumer.dto;

import com.be.dtn_2508_product_service.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLRestriction;

@Getter
@Setter
@Entity
@Table(name = "orders")
@NoArgsConstructor
@AllArgsConstructor
@SQLRestriction("is_deleted = false") // xoá mềm
public class Order extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "customer_id")
    private String customerId;

    @Column(name = "status")
    private String status;

    @Column(name = "total_amount")
    private Integer totalAmount;

}
//create table orders
//        (
//                id varchar(36) not null
//primary key,
//customer_id varchar(255) not null,
//status varchar(255) not null,
//total_amount int not null,
//is_deleted tinyint(1) default 0 null,
//created_date timestamp(6) null,
//created_by varchar(255) null,
//last_modified_date timestamp(6) null,
//last_modified_by varchar(255) null
//        );
