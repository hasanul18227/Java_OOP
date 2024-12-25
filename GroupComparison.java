import java.util.ArrayList;
import java.util.Collections;

public class GroupComparison {

    public static void main(String[] args) {
        // Create ArrayLists for Capstone and OOP groups
        ArrayList<String> capstoneGroup = new ArrayList<>();
        capstoneGroup.add("Mike");
        capstoneGroup.add("Mina");
        capstoneGroup.add("Rasel");
        capstoneGroup.add("Rony");
        capstoneGroup.add("Jack");

        ArrayList<String> oopGroup = new ArrayList<>();
        oopGroup.add("Jack");
        oopGroup.add("Rasel");
        oopGroup.add("Tony");
        oopGroup.add("Mike");
        oopGroup.add("Mina");

        // Sort both groups alphabetically
        Collections.sort(capstoneGroup);
        Collections.sort(oopGroup);

        // Compare the sorted lists
        boolean sameMembers = capstoneGroup.equals(oopGroup);

        // Check if "Alice" is in either group
        boolean aliceInGroup = capstoneGroup.contains("Alice") || oopGroup.contains("Alice");

        // Print the results
        System.out.println("Capstone Group (sorted): " + capstoneGroup);
        System.out.println("OOP Group (sorted): " + oopGroup);

        if (sameMembers) {
            System.out.println("Both groups consist of the same students.");
        } else {
            System.out.println("Both groups do not consist of the same students.");
        }

        if (aliceInGroup) {
            System.out.println("Alice is a member of one of the groups.");
        } else {
            System.out.println("Alice is not a member of either group.");
        }
    }
}