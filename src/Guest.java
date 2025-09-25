import java.time.LocalDateTime;

public class Guest {
    private String name;
    private String mobile;
    private String idProof;
    private int days;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;

    public Guest(String name, String mobile, String idProof, int days) {
        this.name = name;
        this.mobile = mobile;
        this.idProof = idProof;
        this.days = days;
    }

    public String getName() { return name; }
    public String getMobile() { return mobile; }
    public String getIdProof() { return idProof; }
    public int getDays() { return days; }
    public LocalDateTime getCheckIn() { return checkIn; }
    public LocalDateTime getCheckOut() { return checkOut; }

    public void setCheckIn() { checkIn = LocalDateTime.now(); }
    public void setCheckOut() { checkOut = LocalDateTime.now(); }
}