package com.sg.flooring.ui;

import com.sg.flooring.dto.Order;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class FlooringMasterView {
    private UserIO io ;
    public FlooringMasterView(UserIO io) {
        this.io = io;
    }

    public int printMenuAndGetSelection() {
        io.print("  * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *\n" +
                "  * <<Flooring Program>>");
        io.print("  * 1. Display Orders");
        io.print("  * 2. Add an Order");
        io.print("  * 3. Edit an Order");
        io.print("  * 4. Remove an Order");
        io.print("  * 5. Export All Data");
        io.print("  * 6. Quit");
        io.print("""
                 *
                  * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *
                  \
                """);

        return io.readInt("Please select from the above choices.", 1, 6);
    }

    public Order getNewOrderInfo() {

        String CustomerName = io.readString("Please enter Customer Name");
        String State  = io.readString("Please enter State");
        String ProductType  = io.readString("Please enter Product Type");
        BigDecimal area = io.readBigDecimal("Please enter area",new BigDecimal(0),new BigDecimal(100));
        Order currentOrder = new Order();
        currentOrder.setCustomerName(CustomerName);
        currentOrder.setState(State);
        currentOrder.setProductType(ProductType);
        currentOrder.setArea(area);
        return currentOrder;
    }

    public Order getEditOrderInfo(Order order) {
        String CustomerName = io.readString("Please enter Customer Name ("+ order.getCustomerName()+ ")");

        if(!CustomerName.isEmpty()){
            order.setCustomerName(CustomerName);

        }


        String State  = io.readString("Please enter State ("+ order.getState()+")");

        if(!State.isEmpty()){
            order.setState(State);
        }

        String ProductType  = io.readString("Please enter Product Type ("+ order.getProductType()+")");

        if(!ProductType.isEmpty()){
            order.setProductType(ProductType);
        }

        BigDecimal area = io.readBigDecimal("Please enter area ("+ order.getArea()+")");

        if(area.compareTo(order.getArea())!=0){
            order.setArea(area);
        }


        return order;
    }

    public boolean displaySaveChanges(){
       String input = io.readString("Do you want to save changes? (y/n)");
        return !input.toLowerCase().equals("n");
    }

    public void displayExportBanner(){
        io.print("Exporting Data to file.");
    }

    public LocalDate getNewDate() {
        boolean hasErrors = false;

        LocalDate date= LocalDate.now();
        do {
            do {
                try {

                    String stringDate = io.readString("Please enter the date");
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                    date = LocalDate.parse(stringDate, formatter);
                    if (!date.isBefore(LocalDate.now())) {
                        return date;
                    }
                } catch (DateTimeParseException e) {
                    hasErrors = true;
                    displayErrorMessage(e.getMessage());
                }
            } while (date.isBefore(LocalDate.now()));
        } while (hasErrors);

        return date ;
    }

    public void displayCreateOrderBanner() {
        io.print("=== Create Order ===");
    }

    public void displayCreateSuccessBanner() {

        io.readString(
                "Order successfully created.  Please hit enter to continue");
    }

    public void displayDisplayAllBanner() {
        io.print("=== Display All Order ===");
    }

    public void displayOrderList(List<Order> orderList) {
        if(orderList.isEmpty()){
            io.print("No Orders");
            return;
        }
        for (Order currentOrder : orderList) {//displays all of the orders for the date
            String OrderInfo = String.format("#%s : %s %s %s %s %s %s %s %s %s %s %s ",
                    currentOrder.getOrderNumber(),
                    currentOrder.getCustomerName(),
                    currentOrder.getState(),
                    currentOrder.getTaxRate(),
                    currentOrder.getProductType(),
                    currentOrder.getArea(),
                    currentOrder.getCostPerSquareFoot(),
                    currentOrder.getLaborPerSquareFoot(),
                    currentOrder.getMaterialCost(),
                    currentOrder.getLaborCost(),
                    currentOrder.getTax(),
                    currentOrder.getTotal());

            io.print(OrderInfo);
        }

        io.readString("Please hit enter to continue.");
    }

    public void displayDisplayOrderBanner () {
        io.print("=== Display Order ===");
    }

    public int getOrderIdChoice() {
        return io.readInt("Please enter the Order ID.");
    }

    public void displayOrder(Order order) {

        if (order != null) {//if there is a order outputs to the user
            String OrderInfo = String.format("#%s : %s %s %s %s %s %s %s %s %s %s %s ",
                    order.getOrderNumber(),
                    order.getCustomerName(),
                    order.getState(),
                    order.getTaxRate(),
                    order.getProductType(),
                    order.getArea(),
                    order.getCostPerSquareFoot(),
                    order.getLaborPerSquareFoot(),
                    order.getMaterialCost(),
                    order.getLaborCost(),
                    order.getTax(),
                    order.getTotal());

            io.print(OrderInfo);
        } else {
            io.print("No such Order.");
        }

        io.readString("Please hit enter to continue.");
    }

    public void displayRemoveOrderBanner () {
        io.print("=== Remove Order ===");
    }

    public void displayRemoveResult(Order orderRecord) {

        if(orderRecord != null){
            io.print("Order successfully removed.");
        }else{
            io.print("No such Order.");
        }

        io.readString("Please hit enter to continue.");
    }

    public void displayExitBanner() {
        io.print("Good Bye!!!");
    }

    public void displayUnknownCommandBanner() {
        io.print("Unknown Command!!!");
    }

    public void displayErrorMessage(String errorMsg) {
        io.print("=== ERROR ===");
        io.print(errorMsg);
    }

}
