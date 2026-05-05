package com.confectionery.projectcompar.entity;

package com.example.bakerybackend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "laptops")
public class Laptop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String model;
    private String processor;
    private Integer ramGb;
    private String os;
    private Double price;
    private String securityFeatures;

    // Связь Много-к-Одному
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    public Laptop() {}

    public Laptop(String model, String processor, Integer ramGb, String os, Double price, String securityFeatures, Category category) {
        this.model = model;
        this.processor = processor;
        this.ramGb = ramGb;
        this.os = os;
        this.price = price;
        this.securityFeatures = securityFeatures;
        this.category = category;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getProcessor() { return processor; }
    public void setProcessor(String processor) { this.processor = processor; }
    public Integer getRamGb() { return ramGb; }
    public void setRamGb(Integer ramGb) { this.ramGb = ramGb; }
    public String getOs() { return os; }
    public void setOs(String os) { this.os = os; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public String getSecurityFeatures() { return securityFeatures; }
    public void setSecurityFeatures(String securityFeatures) { this.securityFeatures = securityFeatures; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
}