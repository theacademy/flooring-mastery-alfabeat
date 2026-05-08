package com.sg.flooring.service;

import com.sg.flooring.dao.*;
import com.sg.flooring.dto.Order;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class FlooringMasterServiceLayerImplTest {
    OrderDao orderDao = new OrderDaoFileImpl();
    TaxDao taxDao = new TaxDaoFileImpl();
    ProductDao productDao = new ProductDaoFileImpl();
    FlooringMasterServiceLayer testservice = new FlooringMasterServiceLayerImpl(orderDao,taxDao,productDao);
    @Test
    public void testAddGetOrder() throws Exception {
        // Create our method test inputs
        String[] OrderTokens = new String[] {
                "1",                // order number
                "John Doe",         // customer name
                "CA",               // state
                "6.25",             // tax rate
                "Wood",             // product type
                "100.00",           // area
                "5.15",             // cost per square foot
                "4.75",             // labor per square foot
                "515.00",           // material cost
                "475.00",           // labor cost
                "62.50",            // tax
                "1052.50"           // total
        };
        Order order = new Order();
        order.setOrderNumber(Integer.parseInt(OrderTokens[0]));
        order.setCustomerName(OrderTokens[1]);
        order.setState(OrderTokens[2]);

        order.setProductType(OrderTokens[4]);

        try {
            BigDecimal b = new BigDecimal(OrderTokens[3]).setScale(2, RoundingMode.HALF_DOWN);
            order.setTaxRate(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[5]));
            order.setArea(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[6]));
            order.setCostPerSquareFoot(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[7]));
            order.setLaborPerSquareFoot(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[8]));
            order.setMaterialCost(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[9]));
            order.setLaborCost(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[10]));
            order.setTax(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[11]));
            order.setTotal(b);

        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        //  Add the student to the DAO
        testservice.addOrder(LocalDate.now(), order);
        // Get the student from the DAO
        List<Order> retrievedOrder = testservice.getAllOrders(LocalDate.now());

        // Check the data is equal
        assertEquals(order.getArea(),
                retrievedOrder.get(0).getArea(),
                "Checking area.");
        assertEquals(order.getCustomerName(),
                retrievedOrder.get(0).getCustomerName(),
                "Checking CustomerName.");

    }
    @Test
    public void testeditGetOrder() throws Exception {
        // Create our method test inputs
        String[] OrderTokens = new String[] {
                "1",                // order number
                "John Doe",         // customer name
                "CA",               // state
                "6.25",             // tax rate
                "Wood",             // product type
                "100.00",           // area
                "5.15",             // cost per square foot
                "4.75",             // labor per square foot
                "515.00",           // material cost
                "475.00",           // labor cost
                "62.50",            // tax
                "1052.50"           // total
        };
        Order order = new Order();
        order.setOrderNumber(Integer.parseInt(OrderTokens[0]));
        order.setCustomerName(OrderTokens[1]);
        order.setState(OrderTokens[2]);

        order.setProductType(OrderTokens[4]);

        try {
            BigDecimal b = new BigDecimal(OrderTokens[3]).setScale(2, RoundingMode.HALF_DOWN);
            order.setTaxRate(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[5]));
            order.setArea(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[6]));
            order.setCostPerSquareFoot(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[7]));
            order.setLaborPerSquareFoot(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[8]));
            order.setMaterialCost(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[9]));
            order.setLaborCost(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[10]));
            order.setTax(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[11]));
            order.setTotal(b);

        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        //  Add the student to the DAO
        testservice.addOrder(LocalDate.now(), order);
        // Get the student from the DAO
        List<Order> retrievedOrder = testservice.getAllOrders(LocalDate.now());

        // Check the data is equal
        assertEquals(order.getArea(),
                retrievedOrder.get(0).getArea(),
                "Checking area.");
        assertEquals(order.getCustomerName(),
                retrievedOrder.get(0).getCustomerName(),
                "Checking CustomerName.");

        Order newOrder =  retrievedOrder.get(0);
        newOrder.setCustomerName("will");
        order = testservice.editOrder(LocalDate.now(),  newOrder);

        assertEquals(newOrder.getCustomerName(),
                order.getCustomerName(),
                "Checking CustomerName.");
    }
    @Test
    public void testdelete() throws Exception {
        // Create our method test inputs
        String[] OrderTokens = new String[] {
                "1",                // order number
                "John Doe",         // customer name
                "CA",               // state
                "6.25",             // tax rate
                "Wood",             // product type
                "100.00",           // area
                "5.15",             // cost per square foot
                "4.75",             // labor per square foot
                "515.00",           // material cost
                "475.00",           // labor cost
                "62.50",            // tax
                "1052.50"           // total
        };
        Order order = new Order();
        order.setOrderNumber(Integer.parseInt(OrderTokens[0]));
        order.setCustomerName(OrderTokens[1]);
        order.setState(OrderTokens[2]);

        order.setProductType(OrderTokens[4]);

        try {
            BigDecimal b = new BigDecimal(OrderTokens[3]).setScale(2, RoundingMode.HALF_DOWN);
            order.setTaxRate(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[5]));
            order.setArea(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[6]));
            order.setCostPerSquareFoot(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[7]));
            order.setLaborPerSquareFoot(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[8]));
            order.setMaterialCost(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[9]));
            order.setLaborCost(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[10]));
            order.setTax(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[11]));
            order.setTotal(b);

        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        //  Add the student to the DAO
        testservice.addOrder(LocalDate.now(), order);
        // Get the student from the DAO
        List<Order> retrievedOrder = testservice.getAllOrders(LocalDate.now());

        // Check the data is equal
        assertEquals(order.getArea(),
                retrievedOrder.get(0).getArea(),
                "Checking area.");
        assertEquals(order.getCustomerName(),
                retrievedOrder.get(0).getCustomerName(),
                "Checking CustomerName.");
        testservice.removeOrder(LocalDate.now(), retrievedOrder.get(0).getOrderNumber());
        retrievedOrder = testservice.getAllOrders(LocalDate.now());
        assert(retrievedOrder.isEmpty()
                );
    }

    @Test
    public void testExport() throws Exception {
        // Create our method test inputs
        String[] OrderTokens = new String[] {
                "1",                // order number
                "John Doe",         // customer name
                "CA",               // state
                "6.25",             // tax rate
                "Wood",             // product type
                "100.00",           // area
                "5.15",             // cost per square foot
                "4.75",             // labor per square foot
                "515.00",           // material cost
                "475.00",           // labor cost
                "62.50",            // tax
                "1052.50"           // total
        };
        Order order = new Order();
        order.setOrderNumber(Integer.parseInt(OrderTokens[0]));
        order.setCustomerName(OrderTokens[1]);
        order.setState(OrderTokens[2]);

        order.setProductType(OrderTokens[4]);

        try {
            BigDecimal b = new BigDecimal(OrderTokens[3]).setScale(2, RoundingMode.HALF_DOWN);
            order.setTaxRate(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[5]));
            order.setArea(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[6]));
            order.setCostPerSquareFoot(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[7]));
            order.setLaborPerSquareFoot(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[8]));
            order.setMaterialCost(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[9]));
            order.setLaborCost(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[10]));
            order.setTax(b);

            b = BigDecimal.valueOf(Double.valueOf(OrderTokens[11]));
            order.setTotal(b);

        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        //  Add the student to the DAO
        testservice.addOrder(LocalDate.now(), order);
        // Get the student from the DAO
        List<Order> retrievedOrder = testservice.getAllOrders(LocalDate.now());

        // Check the data is equal
        assertEquals(order.getArea(),
                retrievedOrder.get(0).getArea(),
                "Checking area.");
        assertEquals(order.getCustomerName(),
                retrievedOrder.get(0).getCustomerName(),
                "Checking CustomerName.");

    }




}