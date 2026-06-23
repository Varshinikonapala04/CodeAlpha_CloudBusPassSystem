public class BusPass {

    private int passId;
    private String source;
    private String destination;
    private double fare;
    private User user;

    public BusPass(int passId,
                   String source,
                   String destination,
                   double fare,
                   User user) {

        setPassId(passId);
        setSource(source);
        setDestination(destination);
        setFare(fare);
        setUser(user);
    }

    public int getPassId() {
        return passId;
    }

    public void setPassId(int passId) {
        if (passId <= 0) {
            throw new IllegalArgumentException("Pass ID must be positive");
        }
        this.passId = passId;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        if (source == null || source.trim().isEmpty()) {
            throw new IllegalArgumentException("Source cannot be empty");
        }
        this.source = source.trim();
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Destination cannot be empty");
        }
        this.destination = destination.trim();
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        if (fare < 0) {
            throw new IllegalArgumentException("Fare cannot be negative");
        }
        this.fare = fare;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }
        this.user = user;
    }

    public void display() {

        System.out.println("\n----- BUS PASS -----");
        System.out.println("Pass ID: " + passId);
        System.out.println("User: " + user.getName() + " (ID: " + user.getId() + ")");
        System.out.println("Source: " + source);
        System.out.println("Destination: " + destination);
        System.out.println("Fare: Rs." + fare);
    }
}