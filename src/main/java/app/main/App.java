package app.main;

import app.domain.Employee;
import app.domain.User;

public class App {


    public static void main(String[] args) {

        Employee employee = new Employee();

        User user = new User("pp@mail.com", "3214567890");

        employee.setId(70100100);

        System.out.println("El correo  de pepito es " + user.getEmail());

        //employee.create();
        employee.select();



    }



}
