public class Room {
    String type;
    int beds;
    int size;
    double pricePerNight;
    int available;

    // Constructor
    Room(String type, int beds, int size, double pricePerNight, int available) {
        this.type = type;
        this.beds = beds;
        this.size = size;
        this.pricePerNight = pricePerNight;
        this.available = available;
    }

    // Method to display room details
    void displayRoom() {
        System.out.println(type + ":");
        System.out.println("Beds: " + beds);
        System.out.println("Size: " + size + " sqft");
        System.out.println("Price per night: " + pricePerNight);
        System.out.println("Available: " + available);
        System.out.println();
    }
}
