package com.sg.flooring.service;

import com.sg.flooring.dao.FlooringMasterPersistenceException;
import com.sg.flooring.dto.Order;
import com.sg.flooring.dto.Product;
import com.sg.flooring.dto.Tax;

import java.time.LocalDate;
import java.util.List;

public interface FlooringMasterServiceLayer {
    void addOrder(LocalDate date, Order order) throws
            FlooringMasterDataValidationException,
            FlooringMasterPersistenceException;
    List<Order> getAllOrders(LocalDate date) throws
            FlooringMasterPersistenceException;
    Order getOrder(LocalDate date, int orderId) throws
            FlooringMasterPersistenceException;

    Order removeOrder(LocalDate date,int orderId) throws
            FlooringMasterPersistenceException;
    Order editOrder(LocalDate date, Order order) throws
    FlooringMasterPersistenceException;
    void exportdata() throws
            FlooringMasterPersistenceException;
    List<Tax> getAllTaxes() throws
            FlooringMasterPersistenceException;
    Tax getTax(String state) throws
            FlooringMasterPersistenceException;
    List<Product> getAllProducts() throws
            FlooringMasterPersistenceException;
    Product getProduct(String productType) throws
            FlooringMasterPersistenceException;
}
