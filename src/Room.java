import java.time.LocalDateTime;

public class Room {
    private int roomNumber;
    private String type;
    private double price;
    private Guest guest;

    public Room(int roomNumber, String type, double price) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
        this.guest = null;
    }

    public int getRoomNumber() { return roomNumber; }
    public String getType() { return type; }
    public double getPrice() { return price; }
    public Guest getGuest() { return guest; }
    public boolean isEmpty() { return guest == null; }

    public void checkIn(Guest guest) { 
        this.guest = guest;
        guest.setCheckIn();
    }

    public void checkOut() {
        guest.setCheckOut();
        double bill = price * guest.getDays();
        System.out.println("\n💳 Bill for Room " + roomNumber);
        Util.printHeader("Name","Room","Type","Days","Amount");
        Util.printRow(
                guest.getName(),
                String.valueOf(roomNumber),
                type,
                String.valueOf(guest.getDays()),
                "Rs." + bill
        );
        guest = null;
    }

    public LocalDateTime getExpectedCheckOut() {
        if (guest == null) return null;
        return guest.getCheckIn().plusDays(guest.getDays());
    }

    public void reset() { guest = null; }
}