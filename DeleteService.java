import java.util.List;
public class DeleteService{
    private final FileRepository repo = new FileRepository();
    public void delete(int id){
        List<DeliveryPartner> exists = repo.load();
        for(int ind = 0; ind < exists.size(); ind++){
            if (exists.get(ind).getPartnerId() == id){
                exists.remove(ind);
                repo.save(exists);
                System.out.println("Partner removed successfully");
                return;
            }
        }
        System.out.println("Partner ID doesn't exist");
    }
}
