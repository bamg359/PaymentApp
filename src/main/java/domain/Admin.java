package domain;

public class Admin extends User {


    private boolean isAdmin;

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
