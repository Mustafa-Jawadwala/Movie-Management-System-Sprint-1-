import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

class VehicleNotFoundException extends Exception{
	VehicleNotFoundException(String msg){
		super(msg);
	}
}

class DuplicateVehicleException extends Exception{
	DuplicateVehicleException(String msg){
		super(msg);
	}
}

class InvalidPriceException extends Exception{
	InvalidPriceException(String msg){
		super(msg);
	}
}

class Vehicle{
	int vehicleId;
	String brandName;
	String modelName;
	String vehicleType;
	double price;
	
	
	Vehicle(int vehicleId , String brandName , String modelName 
			, String vehicleType , double price){
		this.vehicleId = vehicleId;
		this.brandName = brandName;
		this.modelName = modelName;
		this.vehicleType = vehicleType;
		this.price = price;
	}
	
	void display() {
		System.out.println("Vehicle Id : "+vehicleId);
		System.out.println("Brand Name: "+brandName);
		System.out.println("Model Name: "+modelName);
		System.out.println("Vehicle Type: "+vehicleType);
		System.out.println("Price: "+price);
		System.out.println();
	}
}



public class VehicleManagementSystem {
	static HashMap<Integer , Vehicle > vehicles = new HashMap <Integer , Vehicle> ();
	static Scanner sc = new Scanner(System.in);
	
	
	static void addVehicle() throws DuplicateVehicleException, 
	InvalidPriceException{
		System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (vehicles.containsKey(id)) {
            throw new DuplicateVehicleException("Vehicle ID already exists!");
        }

        System.out.print("Enter Brand Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Model Name: ");
        String model = sc.nextLine();

        System.out.print("Enter Vehicle Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Vehicle Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidPriceException(
                    "Vehicle price must be greater than zero!");
        }

        Vehicle v = new Vehicle(id, name, model,
                            type, price);

        vehicles.put(id, v);

        System.out.println("Vehicle added successfully!");
	}
	
	static void displayVehicles() {
		if (vehicles.isEmpty()) {
            System.out.println("No Vehicle available!");
            return;
        }

        for (Map.Entry<Integer, Vehicle> entry :
                vehicles.entrySet()) {

            entry.getValue().display();
        }
	}

	
	static void searchVehicle() throws VehicleNotFoundException{
		System.out.println("Enter Vehicle Id: ");
		int id = sc.nextInt();
		
		if(!vehicles.containsKey(id)) {
			throw new VehicleNotFoundException("Vehicle Not Found");
		}
		vehicles.get(id).display();
	}
	
	static void updateVehicle() throws MovieNotFoundException, InvalidPriceException {

        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!vehicles.containsKey(id)) {
            throw new MovieNotFoundException(
                    "Vehicle not found!");
        }

        Vehicle v  = vehicles.get(id);

        System.out.print("Enter New Brand Name: ");
        v.modelName = sc.nextLine();

        System.out.print("Enter New Model Name: ");
        v.brandName = sc.nextLine();

        System.out.print("Enter New Vehicle Type: ");
        v.vehicleType = sc.nextLine();

        System.out.print("Enter New Vehicle Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidPriceException(
                    "Invalid Vehicle price!");
        }

        v.price = price;

        System.out.println("Movie updated successfully!");
    }

    // Delete Vehicle
    static void deleteVehicle() throws MovieNotFoundException {

        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();

        if (!vehicles.containsKey(id)) {
            throw new MovieNotFoundException(
                    "Vehicle not found!");
        }

        vehicles.remove(id);

        System.out.println("Movie deleted successfully!");
    }

    // Search by Type
    static void searchByType() {

        sc.nextLine();

        System.out.print("Enter Type: ");
        String type = sc.nextLine();

        boolean found = false;

        for (Vehicle v : vehicles.values()) {

            if (v.vehicleType.equalsIgnoreCase(type)) {
                v.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Vehcile found in this type!");
        }
    }

		
	public static void main(String[] args) {
		
		int choice = 0;
		do{
			try {
				System.out.println("\n===== Vehicle MANAGEMENT SYSTEM =====");
	            System.out.println("1. Add Vehicle");
	            System.out.println("2. Display All Vehicle");
	            System.out.println("3. Search Vehicle");
	            System.out.println("4. Update Vehicle");
	            System.out.println("5. Delete Vehicle");
	            System.out.println("6. Search By Type");
	            System.out.println("7. Exit");
	            
	            System.out.println("Enter your choice: ");
	            choice = sc.nextInt();
	            
	            switch(choice) {
	            case 1:
	            	addVehicle();
	            	break;
	            case 2:
	            	displayVehicles();
	            	break;
	            	
	            case 3:
	            	searchVehicle();
	            	break;
	            case 4:
	            	updateVehicle();
	            	break;
	            case 5:
	            	deleteVehicle();
	            	break;
	            	
	            case 6:
	            	searchByType();
	            	break;
	            case 7:
	            	System.out.println("Thank you 🙂");
	            	break;
	            default:
	            	System.out.println("Invalid Choice");
	            }
	            
			
		}
			catch(VehicleNotFoundException | InvalidPriceException | 
					DuplicateVehicleException e) {
				System.out.println("Error: "+e.getMessage());
			}
			catch(InputMismatchException e) {
				System.out.println("Enter a valid input!");
				sc.nextLine();
			}
			catch(Exception e) {
				System.out.println("Error: "+e);
			}
			
			}while(choice != 7);
		
	}

}
