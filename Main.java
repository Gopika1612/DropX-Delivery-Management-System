import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        CreateService create = new CreateService();
        ReadService read = new ReadService();
        UpdateService update = new UpdateService();
        DeleteService delete = new DeleteService();
        Scanner scan = new Scanner(System.in);
        int choice = 0;
        do{
            System.out.println("\n===== DROPX DELIVERY MANAGEMENT =====");
            System.out.println("1. Register Delivery Partner");
            System.out.println("2. View Delivery Partners");
            System.out.println("3. Update Partner Details");
            System.out.println("4. Delete Delivery Partner");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scan.nextInt();
            int id;
            switch(choice){
                case 1: 
                    System.out.println("REGISTER DELIVERY PARTNER");
                    System.out.print("Enter partner ID: ");
                    id = scan.nextInt();
                    scan.nextLine();
                    System.out.print("Enter name: ");
                    String name = scan.nextLine();
                    System.out.print("Enter phone: ");
                    String phone = scan.nextLine();
                    System.out.print("Enter vehicle type: ");
                    String vehicleType = scan.nextLine();
                    System.out.print("Enter vehicle number: ");
                    String vehicleNumber = scan.nextLine();
                    System.out.print("Available? (yes/no): ");
                    boolean available =scan.nextLine().equalsIgnoreCase("yes");
                    DeliveryPartner partner =new DeliveryPartner(id, name, phone,
                                            vehicleType, vehicleNumber,
                                            available);
                    create.register(partner);
                    break;
                case 2:
                    read.view();
                    break;
                case 3:
                    System.out.print("Enter partner ID to update: ");
                    id = scan.nextInt();
                    scan.nextLine();
                    System.out.print("Enter new name: ");
                    name = scan.nextLine();
                    System.out.print("Enter new phone: ");
                    phone = scan.nextLine();
                    System.out.print("Enter new vehicle type: ");
                    vehicleType = scan.nextLine();
                    System.out.print("Enter new vehicle number: ");
                    vehicleNumber = scan.nextLine();
                    System.out.print("Available? (yes/no): ");
                    available =scan.nextLine().equalsIgnoreCase("yes");
                    update.update(id, name, phone,vehicleType, vehicleNumber,available);
                    break;
                case 4:
                    System.out.print("Enter partner ID to delete: ");
                    id = scan.nextInt();
                    delete.delete(id);
                    break;
                case 5:
                    System.out.println("Thank you for using DropX!");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while(choice != 5);
        scan.close();
    }
}
