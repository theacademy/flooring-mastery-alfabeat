package com.sg.flooring.service;

import com.sg.flooring.dao.FlooringMasterPersistenceException;
import com.sg.flooring.dao.OrderDao;
import com.sg.flooring.dao.ProductDao;
import com.sg.flooring.dao.TaxDao;
import com.sg.flooring.dto.Order;
import com.sg.flooring.dto.Product;
import com.sg.flooring.dto.Tax;

import java.time.LocalDate;
import java.util.List;

public class FlooringMasterServiceLayerImpl implements FlooringMasterServiceLayer {
    OrderDao orderDao;
    TaxDao taxDao;
    ProductDao productDao;
    public FlooringMasterServiceLayerImpl( OrderDao orderDao,    TaxDao taxDao,  ProductDao productDao) {
        this.orderDao = orderDao;
        this.taxDao = taxDao;
        this.productDao = productDao;

    }
    @Override
    public void addOrder(LocalDate date, Order order) throws FlooringMasterDataValidationException, FlooringMasterPersistenceException {
        orderDao.checkdate(date);// gets the dates from the file when needed
        order.setOrderNumber(getnewid(date));// gets the next order number for the date


        validateOrderData(order);// validates the order
        orderDao.addOrder(date,order);
    }

    @Override
    public List<Order> getAllOrders(LocalDate date) throws FlooringMasterPersistenceException {
        orderDao.checkdate(date);
        return  orderDao.getAllOrders(date);

    }

    @Override
    public Order getOrder(LocalDate date, int orderId) throws FlooringMasterPersistenceException {
        return orderDao.getOrder( date, orderId);
    }

    @Override
    public Order removeOrder(LocalDate date, int orderId) throws FlooringMasterPersistenceException {
        return orderDao.removeOrder(date, orderId);
    }

    @Override
    public Order editOrder(LocalDate date, Order order) throws  FlooringMasterPersistenceException {

        return orderDao.editOrder(date, order);
    }

    @Override
    public void exportdata() throws FlooringMasterPersistenceException {
        orderDao.exportAllOrders();
    }

    @Override
    public List<Tax> getAllTaxes() throws FlooringMasterPersistenceException {
        return List.of();
    }

    @Override
    public Tax getTax(String state) throws FlooringMasterPersistenceException {
        return taxDao.getTaxByState(state);
    }

    @Override
    public List<Product> getAllProducts() throws FlooringMasterPersistenceException {
        return List.of();
    }

    @Override
    public Product getProduct(String productType) throws FlooringMasterPersistenceException {

        return productDao.getProduct(productType);
    }
    private void validateOrderData(Order order) throws FlooringMasterDataValidationException{

        if (order.getCustomerName()== null||
                order.getCustomerName().trim().isEmpty() ||
                order.getState()== null||
                order.getState().trim().isEmpty()||

                order.getProductType()== null||
                order.getProductType().trim().isEmpty()||

                order.getArea()== null)
        {

            throw new FlooringMasterDataValidationException(
                    "ERROR: All fields  are required.");

        }
    }

    private int getnewid(LocalDate date) throws FlooringMasterPersistenceException{
        List<Order> temp =orderDao.getAllOrders(date);
        int tempNum=0;

        if (temp!=null){

            for (Order a : temp){
                if (a.getOrderNumber()> tempNum){
                    tempNum= a.getOrderNumber();
                }
            }

            return tempNum+1;
        }

        return tempNum+1;
    }
}
