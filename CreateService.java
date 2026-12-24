import java.util.List;
public class CreateService{
    private final FileRepository repo = new FileRepository();
    public void register(DeliveryPartner partner) {
        List<DeliveryPartner> exists = repo.load();
        if(isExists(partner.getPartnerId())){
            System.out.println("Partner ID already exists");
            return;
        }
        exists.add(partner);
        repo.save(exists);
        System.out.println(partner.getName() +
                           " registered successfully");
    }
    public boolean isExists(int id){
        List<DeliveryPartner> myList = repo.load();
        for(DeliveryPartner each : myList) {
            if (each.getPartnerId() == id)
                return true;
        }
        return false;
    }
}
