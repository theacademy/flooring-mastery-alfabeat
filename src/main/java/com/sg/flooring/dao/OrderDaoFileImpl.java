package com.sg.flooring.dao;

import com.sg.flooring.dto.Order;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class OrderDaoFileImpl implements OrderDao{
    List<Order> orderList = new ArrayList<>();

    private Map<LocalDate, List<Order>> orders = new HashMap<>();
    public static final String FILE = "Orders";
    public static final String dir = "Orders";
    public static final String DELIMITER = "::";
    @Override
    public Order addOrder(LocalDate date, Order order) throws FlooringMasterPersistenceException {

        orders.get(date).add(order);
        return order;

    }

    @Override
    public List<Order> getAllOrders(LocalDate date) throws FlooringMasterPersistenceException {

        return orders.get(date);
    }

    @Override
    public Order getOrder(LocalDate date, int orderId) throws FlooringMasterPersistenceException {

        for (Order order :orders.get(date)){
            if (order.getOrderNumber()== orderId){
                return order;
            }
        }
        return null;
    }

    @Override
    public void checkdate(LocalDate date) throws FlooringMasterPersistenceException {
        if(orders.containsKey(date)){
            return;
        }else {
            loadRoster(date);
        }
    }

    @Override
    public Order removeOrder(LocalDate date, int orderId) throws FlooringMasterPersistenceException {

        for (Order order :orders.get(date)){
            if (order.getOrderNumber()== orderId){
                orders.get(date).remove(order);
                return order;
            }
        }

        return null;
    }
    @Override
    public Order editOrder(LocalDate date, Order order) throws FlooringMasterPersistenceException {
        for (Order aOrder :orders.get(date)){
            if (aOrder.getOrderNumber()== order.getOrderNumber()){
                orders.get(date).remove(aOrder) ;
                orders.get(date).add(order);
                return aOrder;
            }
        }
        return null;
    }

    @Override
    public void exportAllOrders() throws FlooringMasterPersistenceException {
        writeRoster();
    }

    private void loadRoster(LocalDate date) throws FlooringMasterPersistenceException {
        Scanner scanner = null;

        String currentLine;
        Order currentOrder;
        LocalDate fileDate;

        Set<String> fileNames = Stream.of(Objects.requireNonNull(new File(dir).listFiles()))
                .filter(file -> !file.isDirectory())
                .map(File::getName)
                .collect(Collectors.toSet());



        List<Order> fileOrders= new ArrayList<>();
        orders.put(date,fileOrders);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMddyyyy");

        for (String stringDate: fileNames){
            String filePath = "Orders/" + stringDate;
            try {
            // Create Scanner for reading the file
            scanner = new Scanner(
                    new BufferedReader(
                            new FileReader(filePath)));
        } catch (FileNotFoundException e) {
            throw new FlooringMasterPersistenceException(
                    "-_- Could not load data into memory.", e);
        }

            String[] dateFile = stringDate.split("_");
            String dateString = dateFile[1].replace(".txt", "");

            fileDate = LocalDate.parse(dateString, formatter);
            if(date.equals( fileDate)){
                while (scanner.hasNextLine()) {
                    currentLine = scanner.nextLine();
                    currentOrder = unmarshallOrder(currentLine);
                   orders.get(fileDate).add(currentOrder);

                }

            }

        }

        assert scanner != null;
        scanner.close();
    }

    private Order unmarshallOrder(String aOrder){
        String[] OrderTokens =aOrder.split(DELIMITER);




        Order orderFromFile = new Order();



        orderFromFile.setOrderNumber(Integer.parseInt(OrderTokens[0]));
        orderFromFile.setCustomerName(OrderTokens[1]);
        orderFromFile.setState(OrderTokens[2]);

        orderFromFile.setProductType(OrderTokens[4]);

        try {
            BigDecimal b = new BigDecimal(OrderTokens[3]).setScale(2, RoundingMode.HALF_DOWN);
            orderFromFile.setTaxRate(b);

            b = BigDecimal.valueOf(Double.valueOf( OrderTokens[5]));
            orderFromFile.setArea(b);
            b = BigDecimal.valueOf(Double.valueOf( OrderTokens[6]));

            orderFromFile.setCostPerSquareFoot(b);
            b = BigDecimal.valueOf(Double.valueOf( OrderTokens[7]));

            orderFromFile.setLaborPerSquareFoot(b);
            b = BigDecimal.valueOf(Double.valueOf( OrderTokens[8]));

            orderFromFile.setMaterialCost(b);
            b = BigDecimal.valueOf(Double.valueOf( OrderTokens[9]));

            orderFromFile.setLaborCost(b);
            b = BigDecimal.valueOf(Double.valueOf( OrderTokens[10]));

            orderFromFile.setTax(b);
            b = BigDecimal.valueOf(Double.valueOf( OrderTokens[11]));

            orderFromFile.setTotal(b);

        }catch (NumberFormatException e ){

        }


        return orderFromFile;

    }
    private String marshallOrder(Order aOrder){

        String OrderAsText = aOrder.getOrderNumber() + DELIMITER;

        OrderAsText +=        aOrder.getCustomerName() + DELIMITER;
        OrderAsText +=        aOrder.getState() + DELIMITER;
        OrderAsText +=         aOrder.getTaxRate() + DELIMITER;
        OrderAsText +=        aOrder.getProductType() + DELIMITER;
        OrderAsText +=        aOrder.getArea() + DELIMITER;
        OrderAsText +=        aOrder.getCostPerSquareFoot() + DELIMITER;
        OrderAsText +=        aOrder.getLaborPerSquareFoot() + DELIMITER;
        OrderAsText +=        aOrder.getMaterialCost() + DELIMITER;
        OrderAsText +=         aOrder.getLaborCost() + DELIMITER;
        OrderAsText +=        aOrder.getTax() + DELIMITER;
        OrderAsText +=         aOrder.getTotal();


        return OrderAsText;
    }
//
    private void writeRoster() throws FlooringMasterPersistenceException {

        PrintWriter out;
        String fileName ;
        String orderAsText;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMddyyyy");

        for (LocalDate date :orders.keySet()){

            fileName = FILE+"_"+date.format(formatter);
            try {
                out = new PrintWriter(new FileWriter(fileName));
            } catch (IOException e) {
                throw new FlooringMasterPersistenceException(
                        "Could not save order data.", e);
            }


            for (Order currentOrder : orders.get(date)) {
                  orderAsText = marshallOrder(currentOrder);

                     out.println(orderAsText);
                out.flush();
            }
            // Clean up
            out.close();
        }
        }



}
