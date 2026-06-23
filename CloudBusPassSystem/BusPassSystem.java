import java.util.ArrayList;
import java.util.List;

public class BusPassSystem {

    private final List<BusPass> passes = new ArrayList<>();

    public void bookPass(
            int id,
            String source,
            String destination,
            double fare,
            User user) {

        BusPass pass =
                new BusPass(
                        id,
                        source,
                        destination,
                        fare,
                        user);

        passes.add(pass);

        System.out.println(
                "Pass Booked Successfully for "+user.getName());
    }

    public void showPasses() {
        if (passes.isEmpty()) {
            System.out.println("No passes have been booked yet.");
            return;
        }

        for (BusPass p : passes) {
            p.display();
        }
    }
}