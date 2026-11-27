package com.axeldorf.showcase.infrastructure.adapter.out.customerorder;

import jakarta.persistence.*;




import java.time.LocalDateTime;
import java.math.BigDecimal;


@Entity
@Table(name = "customer_order")
public class CustomerOrderEntity {

    @Id
    @Column(name = "id", nullable = false)
    private Integer id;
    @Column(name = "customer_id", nullable = false)
    private Integer customer_id;
    @Column(name = "order_code", nullable = false)
    private String order_code;
    @Column(name = "total_amount", nullable = false)
    private BigDecimal total_amount;
    @Column(name = "status", nullable = false)
    private String status;
    @Column(name = "ordered_at", nullable = false)
    private LocalDateTime ordered_at;

    // Constructores manuales para JPA
    public CustomerOrderEntity() {}

    public CustomerOrderEntity(Integer id, Integer customer_id, String order_code, BigDecimal total_amount, String status, LocalDateTime ordered_at) {
        this.id = id;
        this.customer_id = customer_id;
        this.order_code = order_code;
        this.total_amount = total_amount;
        this.status = status;
        this.ordered_at = ordered_at;
    }

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getCustomer_id() {
        return this.customer_id;
    }

    public void setCustomer_id(Integer customer_id) {
        this.customer_id = customer_id;
    }

    public String getOrder_code() {
        return this.order_code;
    }

    public void setOrder_code(String order_code) {
        this.order_code = order_code;
    }

    public BigDecimal getTotal_amount() {
        return this.total_amount;
    }

    public void setTotal_amount(BigDecimal total_amount) {
        this.total_amount = total_amount;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getOrdered_at() {
        return this.ordered_at;
    }

    public void setOrdered_at(LocalDateTime ordered_at) {
        this.ordered_at = ordered_at;
    }

}