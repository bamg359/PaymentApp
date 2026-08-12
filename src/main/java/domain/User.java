package domain;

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
