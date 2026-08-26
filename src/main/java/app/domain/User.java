package app.domain;

import java.util.Scanner;

public class User {

    public Scanner sc = new Scanner(System.in);

    //Atributes

    private int id;
    private String name;
    private String lastName;
    private String email;
    private String phone;
    private boolean status;


    //Constructores

    public User(){

    }

    public User(int id, String name ,String lastName , String email , String phone , boolean status){

        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.status = status;

    }

    public User(String email , String phone){
        this.email = email;
        this.phone = phone;
    }



    // Getters and setters

    public int getId(){
        return this.id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    // Methods
    public void create(){

        System.out.println("Ingrese el ID del usario");
        this.id = sc.nextInt();
        sc.nextLine();

        System.out.println("Ingrese el nombre del usuario");
        this.name = sc.nextLine();

        System.out.println("Ingrese el apellido del usuario");
        this.lastName = sc.nextLine();

        System.out.println("Ingrese el correo del Usuario");
        this.email = sc.nextLine();

        System.out.println("Ingrese el Teléfono del Usuario");
        this.phone = sc.nextLine();

        System.out.println("Ingrese el status del usuario 1. Activo 0. Inactivo");
        int state = sc.nextInt();
        sc.nextLine();
        this.status = setStatus(state);


    }

    //--------------
    public void select(){
        System.out.println("ID: " + this.id + "\n" +
                "Nombre" + this.name + "\n" +
                "Apellido" + this.lastName + "\n" +
                "Correo" + this.email + "\n" +
                "Telefono" + this.phone + "\n" +
                "Estado" + this.status);

    }
    //------------
    // Helpers

    protected boolean setStatus(int state){
        if (state == 1){
            return true;
        } else{
            return false;
        }
    }


}
