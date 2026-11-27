package com.axeldorf.showcase.infrastructure.adapter.out.customer;

import jakarta.persistence.*;




import java.time.LocalDateTime;



@Entity
@Table(name = "customer")
public class CustomerEntity {

    @Id
    @Column(name = "id", nullable = false)
    private Integer id;
    @Column(name = "full_name", nullable = false)
    private String full_name;
    @Column(name = "email", nullable = false)
    private String email;
    @Column(name = "active", nullable = false)
    private Boolean active;
    @Column(name = "created_at")
    private LocalDateTime created_at;

    // Constructores manuales para JPA
    public CustomerEntity() {}

    public CustomerEntity(Integer id, String full_name, String email, Boolean active, LocalDateTime created_at) {
        this.id = id;
        this.full_name = full_name;
        this.email = email;
        this.active = active;
        this.created_at = created_at;
    }

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFull_name() {
        return this.full_name;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Boolean getActive() {
        return this.active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

}