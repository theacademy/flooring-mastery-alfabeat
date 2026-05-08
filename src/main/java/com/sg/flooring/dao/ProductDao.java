package com.sg.flooring.dao;

import com.sg.flooring.dto.Product;

import java.util.List;

public interface ProductDao {
    List<Product> getAllProducts() throws FlooringMasterPersistenceException;
    Product getProduct(String type) throws FlooringMasterPersistenceException;

}
