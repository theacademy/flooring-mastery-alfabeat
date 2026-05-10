package com.sg.flooring.controller;

import com.sg.flooring.dao.FlooringMasterPersistenceException;
import com.sg.flooring.dto.Order;
import com.sg.flooring.dto.Product;
import com.sg.flooring.dto.Tax;
import com.sg.flooring.service.FlooringMasterDataValidationException;
import com.sg.flooring.service.FlooringMasterServiceLayer;
import com.sg.flooring.ui.FlooringMasterView;

import java.time.LocalDate;
import java.util.List;

public class FlooringMasterController {

    private FlooringMasterView view;
    private FlooringMasterServiceLayer service;

    public FlooringMasterController(FlooringMasterServiceLayer service, FlooringMasterView view) {
        this.service = service;
        this.view = view;
    }

    public void run() {
        boolean keepGoing = true;
        int menuSelection = 0;

        try{//selection for the choices and the main loop
            while (keepGoing) {

                menuSelection = getMenuSelection();

                switch (menuSelection) {
                    case 1:
                        listOrders();
                        break;
                    case 2:
                        createOrder();
                        break;
                    case 3:
                        editOrder();
                        break;
                    case 4:
                        removeOrder();
                        break;
                    case 5:
                        exportData();
                        break;
                    case 6:
                        keepGoing = false;
                        break;
                    default:
                        unknownCommand();
                }

            }
            exitMessage();

        } catch (FlooringMasterPersistenceException e){
            view.displayErrorMessage(e.getMessage());
        }
    }

    private void listOrders() throws FlooringMasterPersistenceException {
        view.displayDisplayAllBanner();

        // get the all of orders for the date and list
        LocalDate date = view.getNewDate();
        List<Order> OrderList = service.getAllOrders(date);
        view.displayOrderList(OrderList);
    }

    private void viewOrder() throws FlooringMasterPersistenceException {
        view.displayDisplayOrderBanner();
        LocalDate date = view.getNewDate();
        int OrderId = view.getOrderIdChoice();
        // method if the menu needs to the changed
        Order Order = service.getOrder(date,OrderId);
        view.displayOrder(Order);
    }
    // gets the menu choice
    private int getMenuSelection() {
        return view.printMenuAndGetSelection();
    }

    private void createOrder() throws FlooringMasterPersistenceException {
        view.displayCreateOrderBanner();
        boolean hasErrors = false;

        do {//creates the order and checks for errors

            LocalDate date = view.getNewDate();
            Order currentOrder = view.getNewOrderInfo();
            Tax tax =service.getTax(currentOrder.getState());
            Product product= service.getProduct(currentOrder.getProductType());
            currentOrder.setTaxRate(tax.getTaxRate());
            currentOrder.setCostPerSquareFoot(product.getCostPerSquareFoot());
            currentOrder.setLaborPerSquareFoot(product.getLaborPerSquareFoot());
            currentOrder.setMaterialCost();
            currentOrder.setLaborCost();
            currentOrder.setTax();
            currentOrder.setTotal();

            try {
                boolean save = view.displaySaveChanges();

                if (save){
                    service.addOrder(date,currentOrder);
                    view.displayCreateSuccessBanner();
                }

                hasErrors = false;

            } catch ( FlooringMasterDataValidationException e) {
                hasErrors = true;
                view.displayErrorMessage(e.getMessage());
            }
        } while (hasErrors);
    }

    private void removeOrder() throws FlooringMasterPersistenceException {
        view.displayRemoveOrderBanner();
        LocalDate date = view.getNewDate();
        int OrderId = view.getOrderIdChoice();
        Order removedOrder = service.removeOrder(date, OrderId);
        view.displayRemoveResult(removedOrder);// displays the removed order
    }

    private void editOrder() throws FlooringMasterPersistenceException {
        view.displayCreateOrderBanner();

        LocalDate date = view.getNewDate();
        int OrderId = view.getOrderIdChoice();
        Order currentOrder= service.getOrder(date, OrderId);
        Order newOrder = view.getEditOrderInfo(currentOrder);
        boolean save = view.displaySaveChanges();
        if (save){
            service.editOrder(date, newOrder);
            //if the info change recalculate the data
            if (!newOrder.getState().equals(currentOrder.getState())){
                Tax tax =service.getTax(newOrder.getState());
                newOrder.setTaxRate(tax.getTaxRate());
                newOrder.setTax();

            }
            if(!newOrder.getProductType().equals(currentOrder.getProductType())){
                Product product= service.getProduct(newOrder.getProductType());
                newOrder.setCostPerSquareFoot(product.getCostPerSquareFoot());
                newOrder.setLaborPerSquareFoot(product.getLaborPerSquareFoot());

                newOrder.setMaterialCost();
                newOrder.setLaborCost();
                newOrder.setTotal();
            }

            service.editOrder(date, newOrder);
        }

    }

    private void exportData() throws FlooringMasterPersistenceException {
        service.exportdata();
        view.displayExportBanner();
    }

    private void unknownCommand() {
        view.displayUnknownCommandBanner();
    }

    private void exitMessage() {
        view.displayExitBanner();
    }
}
