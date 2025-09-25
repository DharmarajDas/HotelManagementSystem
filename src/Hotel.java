import java.util.Scanner;
import java.time.LocalDateTime;

public class Hotel {
    private Room[] rooms;
    private Scanner scanner;

    public Hotel() {
        scanner = new Scanner(System.in);
        rooms = new Room[10];
        initRooms();
        FileManager.loadData(rooms);
    }

    private void initRooms() {
        rooms[0] = new Room(1, "Standard", 1500);
        rooms[1] = new Room(2, "Standard", 1500);
        rooms[2] = new Room(3, "Deluxe", 2500);
        rooms[3] = new Room(4, "Deluxe", 2500);
        rooms[4] = new Room(5, "Suite", 4000);
        rooms[5] = new Room(6, "Suite", 4000);
        rooms[6] = new Room(7, "Family Room", 3000);
        rooms[7] = new Room(8, "Family Room", 3000);
        rooms[8] = new Room(9, "Standard", 1500);
        rooms[9] = new Room(10, "Deluxe", 2500);
    }

    public void start() {
        while (true) {
            System.out.println("\n🏨 Hotel Management System");
            System.out.println("1. Check-In");
            System.out.println("2. Check-Out");
            System.out.println("3. View Occupancy");
            System.out.println("4. Search Guest");
            System.out.println("5. Admin Login");
            System.out.println("6. Exit");

            int choice = Util.validateInt("Enter your choice: ");

            switch (choice) {
                case 1 -> checkIn();
                case 2 -> checkOut();
                case 3 -> viewOccupancy();
                case 4 -> searchGuest();
                case 5 -> adminMenu();
                case 6 -> {
                    FileManager.saveData(rooms);
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("❌ Invalid choice.");
            }
        }
    }

    private void checkIn() {
        System.out.println("\nAvailable Rooms:");
        for (Room r : rooms) {
            if (r.isEmpty())
                System.out.println("Room " + r.getRoomNumber() + " (" + r.getType() + ") - Rs." + r.getPrice());
        }

        int roomNo = Util.validateInt("Enter room number: ");
        Room room = findRoom(roomNo);
        if (room == null || !room.isEmpty()) {
            System.out.println("❌ Invalid or occupied room.");
            return;
        }

        String name = Util.validateName("Enter guest name: ");
        String mobile = Util.validateMobile("Enter 10-digit mobile number: ");
        String idProof = Util.validateIdProof("Enter ID proof (Aadhar/PAN/Passport): ");
        int days = Util.validateInt("Enter number of days: ");

        Guest guest = new Guest(name, mobile, idProof, days);
        room.checkIn(guest);

        FileManager.saveData(rooms);
        System.out.println("✅ Check-in successful!");
    }

    private void checkOut() {
        int roomNo = Util.validateInt("Enter room number to check-out: ");
        Room room = findRoom(roomNo);
        if (room == null || room.isEmpty()) {
            System.out.println("❌ Room vacant or invalid.");
            return;
        }

        room.checkOut();
        FileManager.saveData(rooms);
    }

    private void viewOccupancy() {
        System.out.println("\n📋 Room Occupancy");
        Util.printHeader("Room","Type","Guest","Mobile","ID","Days","Check-in","Check-out");

        for (Room r : rooms) {
            if (r.isEmpty()) {
                Util.printRow(String.valueOf(r.getRoomNumber()), r.getType(), "-", "-", "-", "-", "-", "-");
            } else {
                Guest g = r.getGuest();
                LocalDateTime expectedCheckOut = r.getExpectedCheckOut();
                Util.printRow(
                        String.valueOf(r.getRoomNumber()),
                        r.getType(),
                        g.getName(),
                        g.getMobile(),
                        g.getIdProof(),
                        String.valueOf(g.getDays()),
                        Util.formatDate(g.getCheckIn()),
                        Util.formatDate(expectedCheckOut)
                );
            }
        }
    }

    private void searchGuest() {
        String name = Util.validateName("Enter guest name: ");
        boolean found = false;
        for (Room r : rooms) {
            if (!r.isEmpty() && r.getGuest().getName().equalsIgnoreCase(name)) {
                System.out.println("✅ Guest found in Room " + r.getRoomNumber());
                found = true;
            }
        }
        if (!found) System.out.println("❌ Guest not found.");
    }

    private void adminMenu() {
        System.out.print("Enter admin password: ");
        String pass = scanner.nextLine();
        if (!pass.equals("admin123")) {
            System.out.println("❌ Wrong password!");
            return;
        }

        while (true) {
            System.out.println("\n🔐 Admin Menu");
            System.out.println("1. View All Guests");
            System.out.println("2. Search by Room Number");
            System.out.println("3. Reset All Rooms");
            System.out.println("4. Back");

            int choice = Util.validateInt("Enter your choice: ");
            switch (choice) {
                case 1 -> viewOccupancy();
                case 2 -> {
                    int roomNo = Util.validateInt("Enter room number: ");
                    Room room = findRoom(roomNo);
                    if (room == null) System.out.println("❌ Invalid room.");
                    else if (room.isEmpty()) System.out.println("Room " + roomNo + " is empty.");
                    else {
                        Guest g = room.getGuest();
                        System.out.println("\nRoom " + roomNo + " Details:");
                        Util.printHeader("Name","Mobile","ID","Days","Check-in","Check-out");
                        Util.printRow(
                                g.getName(), g.getMobile(), g.getIdProof(),
                                String.valueOf(g.getDays()),
                                Util.formatDate(g.getCheckIn()),
                                Util.formatDate(room.getExpectedCheckOut())
                        );
                    }
                }
                case 3 -> {
                    for (Room r : rooms) r.reset();
                    FileManager.saveData(rooms);
                    System.out.println("✅ All rooms reset.");
                }
                case 4 -> { return; }
                default -> System.out.println("❌ Invalid choice.");
            }
        }
    }

    private Room findRoom(int roomNo) {
        for (Room r : rooms) if (r.getRoomNumber() == roomNo) return r;
        return null;
    }
}