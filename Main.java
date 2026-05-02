import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter total cards in play: ");
            int totalCards = sc.nextInt();

            System.out.print("Enter opponent monster Rank/Level: ");
            int oppRank = sc.nextInt();

            List<String> valid = new ArrayList<>();
            List<String> impossible = new ArrayList<>();

            for (int fusion = 1; fusion <= 12; fusion++) {
                for (int xyz = 1; xyz <= 12; xyz++) {
                    int total        = fusion + 2 * xyz;
                    int xyzNeeded    = totalCards - oppRank;
                    int fusionNeeded = 2 * oppRank - totalCards;
                    boolean matchesTotal   = total == totalCards;
                    boolean matchesMonster = fusion == fusionNeeded && xyz == xyzNeeded;
                    String combo = "Fusion Lv." + fusion + "  Xyz Rank " + xyz + "  (total=" + total + ")";
                    if (matchesTotal && matchesMonster) {
                        valid.add(combo);
                    } else {
                        impossible.add(combo);
                    }
                }
            }

            System.out.print("\033[H\033[2J");
            System.out.flush();

            System.out.println("=== IMPOSSIBLE (" + impossible.size() + ") ===");
            for (String s : impossible) System.out.println("  " + s);

            System.out.println("\n=== VALID (" + valid.size() + ") ===");
            if (valid.isEmpty()) {
                System.out.println("  None");
            } else {
                for (String s : valid) System.out.println("  " + s);
            }

            System.out.print("\nSearch again? (y/n): ");
            String again = sc.next();
            if (!again.equalsIgnoreCase("y")) break;
        }

        System.out.println("Goodbye!");
        sc.close();
    }
}