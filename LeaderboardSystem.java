import java.util.*;

public class LeaderboardSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 🧠 HashMap stores player name as key and score as value
        HashMap<String, Integer> leaderboard = new HashMap<>();

        while (true) {
            System.out.println("\n--- Leaderboard System (Using HashMap) ---");
            System.out.println("1. Add/Update Player");
            System.out.println("2. View Leaderboard");
            System.out.println("3. Remove Player");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter player name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter player score: ");
                    int score = sc.nextInt();
                    sc.nextLine();

                    // If player exists, update score; otherwise add new
                    leaderboard.put(name, score);
                    System.out.println("✅ Player added/updated successfully!");
                    break;

                case 2:
                    if (leaderboard.isEmpty()) {
                        System.out.println("No players yet!");
                    } else {
                        // Convert HashMap to List for sorting
                        List<Map.Entry<String, Integer>> list = new ArrayList<>(leaderboard.entrySet());

                        // Sort by score (value) in descending order
                        list.sort((a, b) -> b.getValue() - a.getValue());

                        System.out.println("\n🏅 Leaderboard:");
                        int rank = 1;
                        for (Map.Entry<String, Integer> entry : list) {
                            System.out.println(rank + ". " + entry.getKey() + " - " + entry.getValue());
                            rank++;
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter player name to remove: ");
                    String removeName = sc.nextLine();
                    if (leaderboard.remove(removeName) != null) {
                        System.out.println("🗑️ Player removed successfully!");
                    } else {
                        System.out.println("❌ Player not found.");
                    }
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
