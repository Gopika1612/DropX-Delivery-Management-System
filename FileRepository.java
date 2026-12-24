import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
public class FileRepository{
    private final File myFile = new File("dropx.dat");
    public void save(List<DeliveryPartner> partners){
        try{
            FileOutputStream fos = new FileOutputStream(myFile);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(partners);
            oos.close();
            fos.close();
        } catch(IOException ioe){
            System.out.println("Error while saving records");
        }
    }
    @SuppressWarnings("unchecked")
    public List<DeliveryPartner> load(){
        try{
            FileInputStream fis = new FileInputStream(myFile);
            ObjectInputStream ois = new ObjectInputStream(fis);
            List<DeliveryPartner> fetched =(List<DeliveryPartner>) ois.readObject();
            ois.close();
            fis.close();
            return fetched;
        } catch(IOException | ClassNotFoundException e){
        }
        return new ArrayList<DeliveryPartner>();
    }
}
