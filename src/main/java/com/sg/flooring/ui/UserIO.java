package com.sg.flooring.ui;

import java.math.BigDecimal;

public interface UserIO {
    void print(String msg);

    BigDecimal readBigDecimal(String prompt);

    BigDecimal readBigDecimal(String prompt, BigDecimal min, BigDecimal max);

    int readInt(String prompt);

    int readInt(String prompt, int min, int max);


    String readString(String prompt);
}
