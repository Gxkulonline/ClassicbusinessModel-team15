package com.businessmodel.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "productlines")
public class ProductLine {

    @Id
    @Column(name = "productLine", length = 50, nullable = false)
    private String productLine;

    @Column(name = "textDescription", length = 4000)
    private String textDescription;

    @Lob
    @Column(name = "htmlDescription", columnDefinition = "TEXT")
    private String htmlDescription;

    @Column(name = "image", columnDefinition = "BYTEA")
    private byte[] image;

    @OneToMany(mappedBy = "productLine", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Product> products = new ArrayList<>();

    // No-args constructor
    public ProductLine() {}

    // All-args constructor
    public ProductLine(String productLine, String textDescription, String htmlDescription,
                       byte[] image, List<Product> products) {
        this.productLine = productLine;
        this.textDescription = textDescription;
        this.htmlDescription = htmlDescription;
        this.image = image;
        this.products = products;
    }

    // Getters
    public String getProductLine() { return productLine; }
    public String getTextDescription() { return textDescription; }
    public String getHtmlDescription() { return htmlDescription; }
    public byte[] getImage() { return image; }
    public List<Product> getProducts() { return products; }

    // Setters
    public void setProductLine(String productLine) { this.productLine = productLine; }
    public void setTextDescription(String textDescription) { this.textDescription = textDescription; }
    public void setHtmlDescription(String htmlDescription) { this.htmlDescription = htmlDescription; }
    public void setImage(byte[] image) { this.image = image; }
    public void setProducts(List<Product> products) { this.products = products; }
}
