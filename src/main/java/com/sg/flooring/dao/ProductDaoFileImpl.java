package com.sg.flooring.dao;

import com.sg.flooring.dto.Product;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class ProductDaoFileImpl implements ProductDao {
    private Map<String, Product> products = new HashMap<>();

    public static final String FILE = "Products.txt";
    public static final String DELIMITER = "::";

    @Override
    public List<Product> getAllProducts() throws FlooringMasterPersistenceException {
        return List.of();
    }

    @Override
    public Product getProduct(String type) throws FlooringMasterPersistenceException {

        if(!products.isEmpty()){// reads in the data when needed otherwise gets the data from the hashmap
            return products.get(type);
        }else {
            loadRoster();
            if(!products.containsKey(type)){
                throw new FlooringMasterPersistenceException("no product");
            }
            return products.get(type);
        }

    }
    private void loadRoster() throws FlooringMasterPersistenceException {
        Scanner scanner;

        try {
            // Create Scanner for reading the file
            scanner = new Scanner(
                    new BufferedReader(
                            new FileReader(FILE)));
        } catch (FileNotFoundException e) {
            throw new FlooringMasterPersistenceException(
                    "-_- Could not load roster data into memory.", e);
        }
        String currentLine;
        Product currentProduct;

        while (scanner.hasNextLine()) {
            currentLine = scanner.nextLine();
            currentProduct = unmarshallProduct(currentLine);
            products.put(currentProduct.getProductType(), currentProduct);
        }
        scanner.close();
    }
    private Product unmarshallProduct(String aProduct) throws FlooringMasterPersistenceException {
        String[] ProductTokens =aProduct.split(DELIMITER);




        Product productFromFile = new Product();



        productFromFile.setProductType(ProductTokens[0]);
        try {

            BigDecimal b = new BigDecimal(ProductTokens[1]).setScale(2, RoundingMode.HALF_DOWN);
            productFromFile.setCostPerSquareFoot(b);
            b = BigDecimal.valueOf(Double.valueOf( ProductTokens[2]));   ;


            productFromFile.setLaborPerSquareFoot(b);
        }catch (NumberFormatException e ){
            throw new FlooringMasterPersistenceException(
                    "-_- Could not load roster data into memory.", e);
        }


        return productFromFile;

    }
}
