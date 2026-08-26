package app.domain;

import java.util.Scanner;

public class Employee extends User{

    public Scanner sc = new Scanner(System.in);

    //Atributes

    private String role;
    private String area;
    private double salary;

    // Constructor

    public Employee() {

    }

    public Employee(int id, String name, String lastName, String email, String phone, boolean status, String role, String area, double salary) {
        super(id, name, lastName, email, phone, status);
        this.role = role;
        this.area = area;
        this.salary = salary;
    }

    // Getters and setters

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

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
