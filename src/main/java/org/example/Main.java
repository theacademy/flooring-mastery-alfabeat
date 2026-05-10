package org.example;

import com.sg.flooring.controller.FlooringMasterController;
import com.sg.flooring.dao.*;
import com.sg.flooring.service.FlooringMasterServiceLayer;
import com.sg.flooring.service.FlooringMasterServiceLayerImpl;
import com.sg.flooring.ui.FlooringMasterView;
import com.sg.flooring.ui.UserIO;
import com.sg.flooring.ui.UserIOConsoleImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ApplicationContext ctx =
                new ClassPathXmlApplicationContext("applicationContext.xml");
        FlooringMasterController controller =
                ctx.getBean("controller", FlooringMasterController.class);
        controller.run();
        //adding testing
        // adding comments
    }
}