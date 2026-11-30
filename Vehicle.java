import java.io.Serializable;

public class Vehicle implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String id;
    private String type, brand, model, number;
    private double dailyRate;
    private boolean rented;

    public Vehicle(String id, String type, String brand, String model, String number, double dailyRate) {
        this.id=id; this.type=type; this.brand=brand; this.model=model;
        this.number=number; this.dailyRate=dailyRate; this.rented=false;
    }
    public String getId(){ return id; }
    public String getType(){ return type; }
    public String getBrand(){ return brand; }
    public String getModel(){ return model; }
    public String getNumber(){ return number; }
    public double getDailyRate(){ return dailyRate; }
    public boolean isRented(){ return rented; }
    public void setType(String v){ type=v; }
    public void setBrand(String v){ brand=v; }
    public void setModel(String v){ model=v; }
    public void setNumber(String v){ number=v; }
    public void setDailyRate(double v){ dailyRate=v; }
    public void setRented(boolean v){ rented=v; }

    @Override public String toString() {
        return String.format("%-7s | %-8s | %-12s | %-12s | %-13s | Rs.%-8.2f | %s",
                id,type,brand,model,number,dailyRate,rented?"RENTED":"AVAILABLE");
    }
}
