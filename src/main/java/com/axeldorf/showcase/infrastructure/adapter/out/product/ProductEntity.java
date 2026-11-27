package com.axeldorf.showcase.infrastructure.adapter.out.product;

import jakarta.persistence.*;





import java.math.BigDecimal;


@Entity
@Table(name = "product")
public class ProductEntity {

    @Id
    @Column(name = "id", nullable = false)
    private Integer id;
    @Column(name = "sku", nullable = false)
    private String sku;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "description")
    private String description;
    @Column(name = "unit_price", nullable = false)
    private BigDecimal unit_price;
    @Column(name = "stock", nullable = false)
    private Integer stock;

    // Constructores manuales para JPA
    public ProductEntity() {}

    public ProductEntity(Integer id, String sku, String name, String description, BigDecimal unit_price, Integer stock) {
        this.id = id;
        this.sku = sku;
        this.name = name;
        this.description = description;
        this.unit_price = unit_price;
        this.stock = stock;
    }

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getSku() {
        return this.sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getUnit_price() {
        return this.unit_price;
    }

    public void setUnit_price(BigDecimal unit_price) {
        this.unit_price = unit_price;
    }

    public Integer getStock() {
        return this.stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

}