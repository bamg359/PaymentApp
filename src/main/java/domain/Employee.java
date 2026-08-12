package domain;

import java.util.Scanner;

public class Employee extends User{

    public Scanner sc = new Scanner(System.in);

    //Atributes

    private String role;
    private String area;


    // Methods

    @Override
    public void create(){

        super.create();

        System.out.println("Ingrese el role del empleado");
        this.role = sc.nextLine();

        System.out.println("Ingrese el area del empleado");
        this.area = sc.nextLine();


    }

    @Override
    public void select(){

        super.select();

        System.out.println("Role" + role + "\n" +
                "Area" + area);
    }

}
