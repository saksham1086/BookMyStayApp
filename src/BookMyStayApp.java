public class BookMyStayApp {
    public static void main(String[] args) {

                System.out.println("Hotel Room Initialization\n");

                Room singleRoom = new Room("Single Room", 1, 250, 1500.0, 5);
                Room doubleRoom = new Room("Double Room", 2, 400, 2500.0, 3);
                Room suiteRoom = new Room("Suite Room", 3, 750, 5000.0, 2);

                singleRoom.displayRoom();
                doubleRoom.displayRoom();
                suiteRoom.displayRoom();
            }

        }