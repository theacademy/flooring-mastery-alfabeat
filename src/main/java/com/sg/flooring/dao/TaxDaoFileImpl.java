package com.sg.flooring.dao;

import com.sg.flooring.dto.Tax;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class TaxDaoFileImpl implements TaxDao{
    private Map<String, Tax> taxs = new HashMap<>();

    public static final String FILE = "Taxes.txt";
    public static final String DELIMITER = "::";
    @Override
    public List<Tax> getAllTaxes() throws FlooringMasterPersistenceException {
        return List.of();
    }

    @Override
    public Tax getTaxByState(String state) throws FlooringMasterPersistenceException { // reads in the data when needed otherwise gets the data from the hashmap
        if(!taxs.isEmpty()){
            return taxs.get(state);
        }else {
            loadRoster();
            if(!taxs.containsKey(state)){
                throw new FlooringMasterPersistenceException("no State");
            }
            return taxs.get(state);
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
        Tax currentTax;

        while (scanner.hasNextLine()) {
            currentLine = scanner.nextLine();
            currentTax = unmarshallProduct(currentLine);
            taxs.put(currentTax.getStateAbbreviation(), currentTax);
        }
        scanner.close();
    }
    private Tax unmarshallProduct(String aTax) throws FlooringMasterPersistenceException {
        String[] taxTokens =aTax.split(DELIMITER);

        Tax taxFromFile = new Tax();

        taxFromFile.setStateAbbreviation(taxTokens[0]);

        taxFromFile.setStateName(taxTokens[1]);

        try {

            BigDecimal b = new BigDecimal(taxTokens[2]).setScale(2, RoundingMode.HALF_DOWN);
            taxFromFile.setTaxRate(b);
        }catch (NumberFormatException e ){
            throw new FlooringMasterPersistenceException(
                    "-_- Could not load roster data into memory.", e);
        }

        return taxFromFile;

    }
}
