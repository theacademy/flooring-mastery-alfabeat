package com.sg.flooring.dao;

import com.sg.flooring.dto.Order;

import java.time.LocalDate;
import java.util.List;

public interface OrderDao {


    Order addOrder(LocalDate date, Order order)
            throws FlooringMasterPersistenceException;


    List<Order> getAllOrders(LocalDate date)
            throws FlooringMasterPersistenceException;


    Order getOrder(LocalDate date, int OrderId)
            throws FlooringMasterPersistenceException;

    void checkdate(LocalDate date) throws FlooringMasterPersistenceException;
    Order removeOrder(LocalDate date,int OrderId)
            throws FlooringMasterPersistenceException;
    Order editOrder(LocalDate date, Order order)
            throws FlooringMasterPersistenceException;
    void exportAllOrders()
            throws FlooringMasterPersistenceException;
}
