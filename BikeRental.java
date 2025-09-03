import java.io.*;
import java.util.*;

class Bike {
    int id;
    String name;
    double rate;

    Bike(int id, String name, double rate) {
        this.id = id;
        this.name = name;
        this.rate = rate;
    }

    public String getInfo() {
        return id + ". " + name + " - Rs." + rate + "/hr";
    }
}

class Booking {
    String customerName;
    String contact;
    Bike bike;
    int hours;

    Booking(String customerName, String contact, Bike bike, int hours) {
        this.customerName = customerName;
        this.contact = contact;
        this.bike = bike;
        this.hours = hours;
    }

    public double getAmount() {
        return hours * bike.rate;
    }

    public String getBookingInfo() {
        return customerName + " (" + contact + ") \n Bike: " + bike.name +
                " | Hours: " + hours + " | Total: Rs." + getAmount();
    }
}

public class BikeRental {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        String file = "bookings.txt";

        Bike[] bikes = {
                new Bike(1, "Honda Activa", 50),
                new Bike(2, "TVS Apache", 100),
                new Bike(3, "Royal Enfield", 150)
        };

        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Contact Number: ");
        String contact = sc.nextLine();

        System.out.println("\nAvailable Bikes:");
        for (Bike b : bikes) {
            System.out.println(b.getInfo());
        }

        System.out.print("\nSelect Bike ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Bike selectedBike = null;
        for (Bike b : bikes) {
            if (b.id == id) {
                selectedBike = b;
                break;
            }
        }

        if (selectedBike == null) {
            System.out.println("Invalid Bike ID! Exiting...");
            sc.close();
            return;
        }

        System.out.print("Enter Number of Hours: ");
        int hours = Integer.parseInt(sc.nextLine());

        Booking booking = new Booking(name, contact, selectedBike, hours);

        BufferedWriter bw = new BufferedWriter(new FileWriter(file, true));
        bw.write(booking.getBookingInfo() + "\n");
        bw.close();

        System.out.println("\nBooking Confirmed!");
        System.out.println("Total Amount: Rs." + booking.getAmount());

        System.out.println("\nCurrent Bookings:\n");
        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
        br.close();

        sc.close();
    }
}
