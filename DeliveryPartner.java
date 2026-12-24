import java.io.Serializable;
public class DeliveryPartner implements Serializable{
    private static final long serialVersionUID = 1L;
    private int partnerId;
    private String name;
    private String phone;
    private String vehicleType;
    private String vehicleNumber;
    private boolean available;
    public DeliveryPartner(int partnerId, String name, String phone,
                           String vehicleType, String vehicleNumber,
                           boolean available){
        this.partnerId = partnerId;
        this.name = name;
        this.phone = phone;
        this.vehicleType = vehicleType;
        this.vehicleNumber = vehicleNumber;
        this.available = available;
    }
    public int getPartnerId(){
        return partnerId;
    }
    public String getName(){
        return name;
    }
    public String getPhone(){
        return phone;
    }
    public String getVehicleType(){
        return vehicleType;
    }
    public String getVehicleNumber(){
        return vehicleNumber;
    }
    public boolean isAvailable(){
        return available;
    }
    public void setPartnerId(int partnerId){
        this.partnerId = partnerId;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setPhone(String phone){
        this.phone = phone;
    }
    public void setVehicleType(String vehicleType){
        this.vehicleType = vehicleType;
    }
    public void setVehicleNumber(String vehicleNumber){
        this.vehicleNumber = vehicleNumber;
    }
    public void setAvailable(boolean available){
        this.available = available;
    }
    @Override
    public String toString(){
        return "\nPartner ID: " + partnerId +
               "\nName: " + name +
               "\nPhone: " + phone +
               "\nVehicle Type: " + vehicleType +
               "\nVehicle Number: " + vehicleNumber +
               "\nAvailability: " + (available ? "Available" : "Unavailable");
    }
}
