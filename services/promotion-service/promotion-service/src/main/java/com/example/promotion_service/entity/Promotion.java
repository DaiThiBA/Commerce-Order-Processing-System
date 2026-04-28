package com.example.promotion_service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLRestriction;

import java.time.Instant;


@Getter
@Setter
@Entity
@Table(name = "promotions")
@NoArgsConstructor
@AllArgsConstructor
@SQLRestriction("is_deleted = false") // xoá mềm
public class Promotion extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "name")
    @NotNull
    private String name;

    @Column(name = "code", unique = true)
    @NotNull
    private String code;

    @Column(name = "discount_type")
    @NotNull
    private String discountType;

    @Column(name = "discount_value")
    @NotNull
    private Integer discountValue;

    @Column(name = "min_order_value")
    private Integer minOrderValue = 0;

    @Column(name = "start_date")
    private Instant startDate;

    @Column(name = "end_date")
    private Instant endDate;

    @Column(name = "usage_limit")
    private Integer usageLimit;

}


//id varchar(36) not null
//primary key,
//name varchar(255) not null, -- Tên chương trình
//code varchar(50) not null, -- Mã giảm giá (VD: KM2026)
//discount_type varchar(20) not null, -- Loại: 'PERCENT' hoặc 'AMOUNT' (giảm 20% trên tổng đơn hàng / giảm 100k trên tổng đơn hàng)
//discount_value int not null, -- Giá trị giảm
//min_order_value int default 0, -- Đơn hàng tối thiểu để áp dụng
//start_date datetime null, -- Ngày bắt đầu
//end_date datetime null, -- Ngày kết thúc
//usage_limit int null, -- Giới hạn số lần sử dụng (null = không giới hạn) -100