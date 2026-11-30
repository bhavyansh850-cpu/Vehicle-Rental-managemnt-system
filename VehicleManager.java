import java.io.*;
import java.util.*;

public class VehicleManager {
    private final Map<String,Vehicle> vehicles = new LinkedHashMap<>();
    private final List<Rental> rentals = new ArrayList<>();
    private static final String DATA_FILE = "vehicle-data.ser";

    @SuppressWarnings("unchecked")
    public VehicleManager() {
        File file=new File(DATA_FILE);
        if(file.exists()) {
            try(ObjectInputStream in=new ObjectInputStream(new FileInputStream(file))) {
                vehicles.putAll((Map<String,Vehicle>)in.readObject());
                rentals.addAll((List<Rental>)in.readObject());
            } catch(Exception e) {
                System.out.println("Could not load saved data. Starting with an empty system.");
            }
        }
    }
    private void save() {
        try(ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            out.writeObject(vehicles); out.writeObject(rentals);
        } catch(IOException e) { System.out.println("Warning: data could not be saved: "+e.getMessage()); }
    }
    public boolean addVehicle(Vehicle v) {
        if(vehicles.containsKey(v.getId()) || findByNumber(v.getNumber())!=null) return false;
        vehicles.put(v.getId(),v); save(); return true;
    }
    public Collection<Vehicle> getVehicles(){return Collections.unmodifiableCollection(vehicles.values());}
    public Vehicle findById(String id){return vehicles.get(id);}
    public Vehicle findByNumber(String number){
        for(Vehicle v:vehicles.values()) if(v.getNumber().equalsIgnoreCase(number)) return v;
        return null;
    }
    public boolean updateVehicle(String id,String type,String brand,String model,String number,double rate) {
        Vehicle v=vehicles.get(id); if(v==null || v.isRented()) return false;
        Vehicle other=findByNumber(number);
        if(other!=null && other!=v) return false;
        v.setType(type); v.setBrand(brand); v.setModel(model); v.setNumber(number); v.setDailyRate(rate);
        save(); return true;
    }
    public boolean deleteVehicle(String id) {
        Vehicle v=vehicles.get(id); if(v==null || v.isRented()) return false;
        vehicles.remove(id); save(); return true;
    }
    public Rental rentVehicle(String vehicleId,String customer,String phone,int days) {
        Vehicle v=vehicles.get(vehicleId);
        if(v==null || v.isRented() || days<=0) return null;
        String rentalId="R"+(rentals.size()+1);
        Rental r=new Rental(rentalId,vehicleId,customer,phone,days,v.getDailyRate());
        rentals.add(r); v.setRented(true); save(); return r;
    }
    public Rental returnVehicle(String rentalId) {
        for(Rental r:rentals) if(r.getRentalId().equalsIgnoreCase(rentalId) && !r.isReturned()) {
            r.setReturned(true);
            Vehicle v=vehicles.get(r.getVehicleId());
            if(v!=null) v.setRented(false);
            save(); return r;
        }
        return null;
    }
    public List<Rental> getRentals(){return Collections.unmodifiableList(rentals);}
}
