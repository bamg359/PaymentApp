package app.domain;

public class Admin extends User {


    private boolean isAdmin;

    // Constructor

    public Admin(){

    }

    public Admin(int id, String name, String lastName, String email, String phone, boolean status, boolean isAdmin) {
        super(id, name, lastName, email, phone, status);
        this.isAdmin = isAdmin;
    }

    // Getter and Setter


    public boolean isAdmin() {
        return isAdmin;
    }

    public void setAdmin(boolean admin) {
        isAdmin = admin;
    }

    //Metodos

    @Override
    public void create() {
        super.create();

        System.out.println("Indique 1. es Admin 2. No es admin");
        int state = sc.nextInt();
        this.isAdmin = setStatus(state);
    }

    @Override
    protected boolean setStatus(int state) {
        return super.setStatus(state);
    }
}
