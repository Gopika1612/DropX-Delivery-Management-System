import java.util.List;
public class UpdateService {
    private final FileRepository repo = new FileRepository();
    public void update(int id, String name, String phone,String vehicleType, String vehicleNumber,boolean available){
        List<DeliveryPartner> exists = repo.load();
        for(DeliveryPartner each : exists){
            if(each.getPartnerId() == id){
                each.setName(name);
                each.setPhone(phone);
                each.setVehicleType(vehicleType);
                each.setVehicleNumber(vehicleNumber);
                each.setAvailable(available);
                repo.save(exists);
                System.out.println("Partner details updated");
                return;
            }
        }
        System.out.println("Partner ID doesn't exist");
    }
}
