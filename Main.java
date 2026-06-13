import java.util.*;

class SocialNetwork {

    private Map<String, List<String>> network = new HashMap<>();

    // add user
    public void addUser(String user) {
        network.putIfAbsent(user, new ArrayList<>());
    }

    // add friendship
    public void addFriendship(String u1, String u2) {
        network.putIfAbsent(u1, new ArrayList<>());
        network.putIfAbsent(u2, new ArrayList<>());

        network.get(u1).add(u2);
        network.get(u2).add(u1);
    }

    // print friends
    public void printFriends(String user) {
        if (network.containsKey(user)) {
            System.out.println(user + "'s friends: " + network.get(user));
        } else {
            System.out.println("User not found!");
        }
    }

    // degree centrality
    public void degree(String user) {
        if (network.containsKey(user)) {
            System.out.println(user + " connections: " + network.get(user).size());
        } else {
            System.out.println("User not found!");
        }
    }

    // display full network
    public void display() {
        System.out.println("\n--- Social Network ---");
        for (String user : network.keySet()) {
            System.out.println(user + " -> " + network.get(user));
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SocialNetwork sn = new SocialNetwork();

        while (true) {
            System.out.println("\n===== SOCIAL NETWORK MENU =====");
            System.out.println("1. Add User");
            System.out.println("2. Add Friendship");
            System.out.println("3. Show Friends");
            System.out.println("4. Degree Centrality");
            System.out.println("5. Display Network");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter user name: ");
                    String user = sc.nextLine();
                    sn.addUser(user);
                    System.out.println("User added!");
                    break;

                case 2:
                    System.out.print("Enter user 1: ");
                    String u1 = sc.nextLine();
                    System.out.print("Enter user 2: ");
                    String u2 = sc.nextLine();
                    sn.addFriendship(u1, u2);
                    System.out.println("Friendship added!");
                    break;

                case 3:
                    System.out.print("Enter user name: ");
                    sn.printFriends(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter user name: ");
                    sn.degree(sc.nextLine());
                    break;

                case 5:
                    sn.display();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
