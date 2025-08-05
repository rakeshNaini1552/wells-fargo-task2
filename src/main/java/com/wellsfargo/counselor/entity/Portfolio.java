package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "total_value")
    private Double totalValue;

    @Column(name = "created_at")
    private Date createdAt;

    @OneToOne
    @JoinColumn(name = "client_id", unique = true)
    private Client client;

    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Security> securities = new ArrayList<>();

    public Portfolio(Double totalValue, Date createdAt, Client client) {
        this.totalValue = totalValue;
        this.createdAt = createdAt;
        this.client = client;
    }

    public Portfolio() {}

    public Long getId() { return id; }
    public Double getTotalValue() { return totalValue; }
    public Date getCreatedAt() { return createdAt; }
    public Client getClient() { return client; }
    public List<Security> getSecurities() { return securities; }

    public void setTotalValue(Double totalValue) { this.totalValue = totalValue; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
    public void setClient(Client client) { this.client = client; }
    public void setSecurities(List<Security> securities) { this.securities = securities; }
}
