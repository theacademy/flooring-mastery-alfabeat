package com.sg.flooring.dto;

import java.math.BigDecimal;

public class Product {
    private String productType;
    private BigDecimal costPerSquareFoot;
    private BigDecimal laborPerSquareFoot;

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public BigDecimal getCostPerSquareFoot() {
        return costPerSquareFoot;
    }

    public void setCostPerSquareFoot(BigDecimal costPerSquareFoot) {
        this.costPerSquareFoot = costPerSquareFoot;
    }

    public BigDecimal getLaborPerSquareFoot() {
        return laborPerSquareFoot;
    }

    public void setLaborPerSquareFoot(BigDecimal laborPerSquareFoot) {
        this.laborPerSquareFoot = laborPerSquareFoot;
    }
}
