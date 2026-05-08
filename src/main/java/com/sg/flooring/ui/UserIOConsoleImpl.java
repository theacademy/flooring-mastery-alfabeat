package com.sg.flooring.ui;

import com.sg.flooring.dto.Order;
import com.sg.flooring.dto.Product;
import com.sg.flooring.dto.Tax;
import com.sg.flooring.service.FlooringMasterDataValidationException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;

public class UserIOConsoleImpl implements UserIO{
    private Scanner input = new Scanner(System.in);
    private String stringInput;
    @Override
    public void print(String msg) {
        System.out.println(msg);
    }

    @Override
    public BigDecimal readBigDecimal(String prompt) {
        boolean hasErrors = false;
        BigDecimal bigDecimal = null;
        do {
            print(prompt);

            try {
                stringInput = input.nextLine();
                double temp = Double.parseDouble(stringInput);
                bigDecimal = new BigDecimal(temp).setScale(2, BigDecimal.ROUND_HALF_UP);
                hasErrors = false;
            } catch (NumberFormatException e) {
                hasErrors = true;
                print(e.getMessage());
            }
        } while (hasErrors);
        return bigDecimal;

    }

    @Override
    public BigDecimal readBigDecimal(String prompt, BigDecimal min, BigDecimal max) {
        BigDecimal bigDecimal;
        boolean contiune = true;
        while (contiune){
            print(prompt);
            stringInput = input.nextLine();
            double temp = Double.parseDouble(stringInput);
            bigDecimal = new BigDecimal(temp).setScale(2, BigDecimal.ROUND_HALF_UP);

            if (bigDecimal.compareTo(min) == 1|| bigDecimal.compareTo(max)==-1){
                return bigDecimal;

            }
        }

        return new BigDecimal(0);
    }



    @Override
    public int readInt(String prompt) {
        boolean hasErrors = false;
        BigDecimal bigDecimal = null;
        do {
            print(prompt);

            try {
                stringInput = input.nextLine();
                stringInput = input.nextLine();
                return Integer.parseInt(stringInput);

            } catch (NumberFormatException e) {
                hasErrors = true;
                print(e.getMessage());
            }
        } while (hasErrors);
        return 0;


    }

    @Override
    public int readInt(String prompt, int min, int max) {
        boolean hasErrors = false;
        BigDecimal bigDecimal = null;
        do {
        boolean contiune = true;
        while (contiune){
            print(prompt);
            try {
            stringInput = input.nextLine();
            int temp = Integer.parseInt(stringInput);

            if (min < temp || max > temp){
                return Integer.parseInt(stringInput);
            }

            } catch (NumberFormatException e) {
                hasErrors = true;
                print(e.getMessage());
            }
        }

    } while (hasErrors);
        return 0;
    }



    @Override
    public String readString(String prompt) {
        print(prompt);
        stringInput = input.nextLine();
        return (stringInput);
    }

}

