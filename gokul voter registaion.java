import java.util.HashMap;
import java.util.Scanner;

public class VoterRegistration {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // HashMap to store unique voterId → voterName
        HashMap<String, String> voters = new HashMap<>();

        while (true) {
            System.out.println("\n1. Register Voter");
            System.out.println("2. Display All Voters");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Voter ID: ");
                    String id = sc.nextLine();

                    if (voters.containsKey(id)) {
                        System.out.println("❌ This Voter ID already exists! Duplicate not allowed.");
                    } else {
                        System.out.print("Enter Voter Name: ");
                        String name = sc.nextLine();
                        voters.put(id, name);
                        System.out.println("✔ Voter registered successfully!");
                    }
                    break;

                case 2:
                    System.out.println("\n--- Registered Voters ---");
                    for (String key : voters.keySet()) {
                        System.out.println("Voter ID: " + key + ", Name: " + voters.get(key));
                    }
                    break;

                case 3:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid Option!");
            }
        }
    }
}
