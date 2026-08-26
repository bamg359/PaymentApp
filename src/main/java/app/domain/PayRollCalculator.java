package app.domain;

import java.util.Date;

public class PayRollCalculator {


    private int payRollId;
    private Date payRollDate;
    private Employee employee;
    private PaymentDiscount paymentDiscount;


    public PayRollCalculator() {
    }

    public PayRollCalculator(int payRollId, Date payRollDate, Employee employee, PaymentDiscount paymentDiscount) {
        this.payRollId = payRollId;
        this.payRollDate = payRollDate;
        this.employee = employee;
        this.paymentDiscount = paymentDiscount;
    }


    public int getPayRollId() {
        return payRollId;
    }

    public void setPayRollId(int payRollId) {
        this.payRollId = payRollId;
    }

    public Date getPayRollDate() {
        return payRollDate;
    }

    public void setPayRollDate(Date payRollDate) {
        this.payRollDate = payRollDate;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public PaymentDiscount getPaymentDiscount() {
        return paymentDiscount;
    }

    public void setPaymentDiscount(PaymentDiscount paymentDiscount) {
        this.paymentDiscount = paymentDiscount;
    }


    public double calculateTotalDiscount(double salary, double healthDiscount, double pensionDiscount){
        return salary;
    }

}
