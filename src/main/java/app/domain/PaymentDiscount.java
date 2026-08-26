package app.domain;

public class PaymentDiscount {

    private int discountId;
     private double healthDiscount;
     private double pensionDiscount;


     public PaymentDiscount() {
     }

    public PaymentDiscount(int discountId, double healthDiscount, double pensionDiscount) {
        this.discountId = discountId;
        this.healthDiscount = healthDiscount;
        this.pensionDiscount = pensionDiscount;
    }


    public int getDiscountId() {
        return discountId;
    }

    public void setDiscountId(int discountId) {
        this.discountId = discountId;
    }

    public double getHealthDiscount() {
        return healthDiscount;
    }

    public void setHealthDiscount(double healthDiscount) {
        this.healthDiscount = healthDiscount;
    }

    public double getPensionDiscount() {
        return pensionDiscount;
    }

    public void setPensionDiscount(double pensionDiscount) {
        this.pensionDiscount = pensionDiscount;
    }


    public double calculateHealtDiscount(double salary){
         return salary;
    }

    public double calculatePensionDiscount(double salary){
         return salary;
    }




}
