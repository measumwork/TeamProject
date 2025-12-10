package TeamProject;
import java.util.Scanner;

// --------------------- Car Class ---------------------
class Car {
    private String model;
    private String brand;
    private double price;

    // Constructor
    public Car(String model, String brand, double price) {
        this.model = model;
        this.brand = brand;
        this.price = price;
    }

    // Getters & Setters
    public String getModel() {
        return model;
    }

    public String getBrand() {
        return brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Display Car Information
    public void display() {
        System.out.println("Model: " + model + ", Brand: " + brand + ", Price: " + String.format("%.2f", price));
    }
}

// --------------------- Showroom Class ---------------------
class Showroom {
    private Car[] cars = new Car[100]; // showroom capacity
    private int count = 0;

    // Add a new car 
    public void addCar(Car car) {
        if (count < cars.length) {
            cars[count] = car;
            count++;
            System.out.println("Car added successfully!");
        } else {
            System.out.println("Showroom is full (Capacity: " + cars.length + "). Cannot add more cars!");
        }
    }

    // Display all cars
    public void viewCars() {
        if (count == 0) {
            System.out.println("No cars available!");
            return;
        }
        System.out.println("\n--- Car List ---");
        for (int i = 0; i < count; i++) {
            cars[i].display();
        }
    }

    // Search car by model
    public void searchCar(String model) {
        for (int i = 0; i < count; i++) {
            if (cars[i].getModel().equalsIgnoreCase(model)) {
                System.out.println("Car Found:");
                cars[i].display();
                return;
            }
        }
        System.out.println("Car not found!");
    }

    // Update car price
    public void updatePrice(String model, double newPrice) {
        for (int i = 0; i < count; i++) {
            if (cars[i].getModel().equalsIgnoreCase(model)) {
                cars[i].setPrice(newPrice);
                System.out.println("Price updated successfully!");
                return;
            }
        }
        System.out.println("Car not found!");
    }

    // Delete a car 
    public void deleteCar(String model) {
        for (int i = 0; i < count; i++) {
            if (cars[i].getModel().equalsIgnoreCase(model)) {
                // Shift remaining cars to fill the gap 
                for (int j = i; j < count - 1; j++) {
                    cars[j] = cars[j + 1];
                }
                count--;
                cars[count] = null; 
                
                System.out.println("Car deleted successfully!");
                return;
            }
        }
        System.out.println("Car not found!");
    }
}

// --------------------- Main Class ---------------------
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Showroom showroom = new Showroom();

        while (true) {
            System.out.println("\n===== Car Showroom Management System =====");
            System.out.println("1. Add Car");
            System.out.println("2. View All Cars");
            System.out.println("3. Search Car");
            System.out.println("4. Update Car Price");
            System.out.println("5. Delete Car");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            
            if (!input.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                input.nextLine();
                continue;
            }
            
            int choice = input.nextInt();
            input.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Model: ");
                        String model = input.nextLine();
                        System.out.print("Enter Brand: ");
                        String brand = input.nextLine();
                        System.out.print("Enter Price: ");
                        
                        double price;
                        if (input.hasNextDouble()) {
                            price = input.nextDouble();
                        } else {
                            System.out.println("Invalid price format. Returning to menu.");
                            input.nextLine();
                            break;
                        }
                        input.nextLine();

                        Car car = new Car(model, brand, price);
                        showroom.addCar(car);
                        break;

                    case 2:
                        showroom.viewCars();
                        break;

                    case 3:
                        System.out.print("Enter Model to Search: ");
                        String searchModel = input.nextLine();
                        showroom.searchCar(searchModel);
                        break;

                    case 4:
                        System.out.print("Enter Model to Update Price: ");
                        String updateModel = input.nextLine();
                        System.out.print("Enter New Price: ");
                        
                        double newPrice;
                        if (input.hasNextDouble()) {
                            newPrice = input.nextDouble();
                        } else {
                            System.out.println("Invalid price format. Returning to menu.");
                            input.nextLine();
                            break;
                        }
                        input.nextLine();
                        
                        showroom.updatePrice(updateModel, newPrice);
                        break;

                    case 5:
                        System.out.print("Enter Model to Delete: ");
                        String deleteModel = input.nextLine();
                        showroom.deleteCar(deleteModel);
                        break;

                    case 6:
                        System.out.println("Exiting... Thank you!");
                        input.close();
                        return;

                    default:
                        System.out.println("Invalid Option! Try again.");
                        break;
                }
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
    }
}