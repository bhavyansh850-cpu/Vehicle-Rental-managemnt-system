import java.io.Serializable;
import java.time.LocalDate;

public class Rental implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String rentalId, vehicleId, customerName, phone;
    private final LocalDate issueDate;
    private final int days;
    private boolean returned;
    private double finalCharge;

    public Rental(String rentalId, String vehicleId, String customerName, String phone, int days, double rate) {
        this.rentalId=rentalId; this.vehicleId=vehicleId; this.customerName=customerName;
        this.phone=phone; this.days=days; this.issueDate=LocalDate.now();
        this.finalCharge=days*rate; this.returned=false;
    }
    public String getRentalId(){return rentalId;}
    public String getVehicleId(){return vehicleId;}
    public String getCustomerName(){return customerName;}
    public String getPhone(){return phone;}
    public LocalDate getIssueDate(){return issueDate;}
    public int getDays(){return days;}
    public boolean isReturned(){return returned;}
    public double getFinalCharge(){return finalCharge;}
    public void setReturned(boolean v){returned=v;}
    public void setFinalCharge(double v){finalCharge=v;}
    @Override public String toString(){
        return String.format("%-8s | %-7s | %-18s | %-12s | %-10s | %-5d | Rs.%-9.2f | %s",
                rentalId,vehicleId,customerName,phone,issueDate,days,finalCharge,returned?"RETURNED":"ACTIVE");
    }
}
