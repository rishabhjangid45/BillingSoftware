package main;

import admin.AddItems;
import admin.AdminPanel;
import admin.RegisterEmployee;
import database.DbOperations;
import employee.BillingPanel;
import employee.EmployeePanel;
import getterandsetter.RegisterModel;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        new Login().setVisible(true);
//        new AdminPanel().setVisible(true);
//        RegisterModel rm = new RegisterModel();
//        rm.setName("Rishabh");
//        rm.setEmail("rishabh@gmail.com");
//        rm.setGender("MALE");
//        rm.setModule("Employee");
//        rm.setPhone_no("9928588953");
//        rm.setPassword("rishabhhh");
//        new EmployeePanel(rm).setVisible(true);
////        new BillingPanel(rm).setVisible(true);

//

    }
}