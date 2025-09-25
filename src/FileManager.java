import java.io.*;

public class FileManager {
    private static final String FILE_NAME = "hotel_data.txt";

    public static void saveData(Room[] rooms) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Room r : rooms) {
                if (!r.isEmpty()) {
                    Guest g = r.getGuest();
                    bw.write(r.getRoomNumber() + "," + r.getType() + "," + r.getPrice() + ","
                            + g.getName() + "," + g.getMobile() + "," + g.getIdProof() + ","
                            + g.getDays() + "," + g.getCheckIn() + "," + g.getCheckOut());
                }
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    public static void loadData(Room[] rooms) {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                int roomNo = Integer.parseInt(parts[0]);
                String type = parts[1];
                double price = Double.parseDouble(parts[2]);
                String name = parts[3];
                String mobile = parts[4];
                String id = parts[5];
                int days = Integer.parseInt(parts[6]);
                Guest g = new Guest(name, mobile, id, days);
                rooms[roomNo - 1] = new Room(roomNo, type, price);
                rooms[roomNo - 1].checkIn(g);
            }
        } catch (IOException e) { System.out.println("Error loading data: " + e.getMessage()); }
    }
}