package com.sg.flooring.dao;

import com.sg.flooring.dto.Tax;

import java.util.List;

public interface TaxDao {
    List<Tax> getAllTaxes() throws FlooringMasterPersistenceException;
    Tax getTaxByState(String state) throws FlooringMasterPersistenceException;

}
