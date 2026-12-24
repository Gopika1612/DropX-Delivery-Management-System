import java.util.List;
public class ReadService{
    private final FileRepository repo = new FileRepository();
    public void view(){
        List<DeliveryPartner> exists = repo.load();
        if(exists.isEmpty()){
            System.out.println("No delivery partners found");
            return;
        }
        for(DeliveryPartner each : exists){
            System.out.println(each);
            System.out.println("----------------------");
        }
    }
}
