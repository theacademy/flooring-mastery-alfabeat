package com.sg.flooring.dto;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Order {
    private int orderNumber;
    private  String customerName;
    private String state;
    private BigDecimal taxRate= new BigDecimal(0).setScale(2, RoundingMode.HALF_DOWN);
    private String productType;
    private BigDecimal area= new BigDecimal(0).setScale(2, RoundingMode.HALF_DOWN);
    private BigDecimal costPerSquareFoot= new BigDecimal(0).setScale(2, RoundingMode.HALF_DOWN);
    private  BigDecimal laborPerSquareFoot= new BigDecimal(0).setScale(2, RoundingMode.HALF_DOWN);
    private BigDecimal materialCost= new BigDecimal(0).setScale(2, RoundingMode.HALF_DOWN);
    private BigDecimal laborCost= new BigDecimal(0).setScale(2, RoundingMode.HALF_DOWN);
    private BigDecimal tax= new BigDecimal(0).setScale(2, RoundingMode.HALF_DOWN);
    private BigDecimal total= new BigDecimal(0).setScale(2, RoundingMode.HALF_DOWN);



    public int getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(int orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public BigDecimal getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(BigDecimal taxRate) {
        this.taxRate = taxRate;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public BigDecimal getArea() {
        return area;
    }

    public void setArea(BigDecimal area) {
        this.area = area;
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

    public BigDecimal getMaterialCost() {
        return materialCost;
    }

    public void setMaterialCost() {
        this.materialCost = (this.area.multiply(this.costPerSquareFoot) );


    }
    public void setMaterialCost(BigDecimal materialCost){
        this.materialCost = materialCost;
    }

    public BigDecimal getLaborCost() {
        return laborCost;
    }

    public void setLaborCost(BigDecimal laborCost) {
        this.laborCost = laborCost;
    }

    public void setLaborCost() {
        this.laborCost = (this.area.multiply(this.laborPerSquareFoot) );

    }

    public BigDecimal getTax() {
        return tax;
    }

    public void setTax() {
        this.tax = (this.materialCost.add(this.laborCost)).multiply(this.taxRate.divide(BigDecimal.valueOf(100)) );

    }

    public void setTax(BigDecimal tax) {
        this.tax = tax;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal() {
        this.total = this.tax.add(this.materialCost.add(this.laborCost));
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}
