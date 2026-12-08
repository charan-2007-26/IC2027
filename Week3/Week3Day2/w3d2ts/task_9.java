import java.util.*;

public class task_9 {
    static ArrayList<String> list = new ArrayList<>();

    static void addMovie(String name) {
        name = name.trim();
        if (name.isEmpty()) return;
        for (String m : list) {
            if (m.equalsIgnoreCase(name)) {
                System.out.println("Duplicate skipped: " + name);
                return;
            }
        }
        list.add(name);
        System.out.println("Added: " + name);
    }

    static void removeWatched(String name) {
        boolean removed = list.removeIf(m -> m.equalsIgnoreCase(name.trim()));
        System.out.println(removed ? "Removed: " + name : "Not found: " + name);
    }

    static void searchMovie(String query) {
        String q = query.trim().toLowerCase();
        list.stream()
            .filter(m -> m.toLowerCase().contains(q))
            .forEach(m -> System.out.println("Match: " + m));
    }

    static void displayAll() {
        System.out.println("All Movies: " + (list.isEmpty() ? "Empty" : list));
    }

    static void displaySorted() {
        List<String> sorted = new ArrayList<>(list);
        sorted.sort(String.CASE_INSENSITIVE_ORDER);
        System.out.println("Sorted Movies: " + (sorted.isEmpty() ? "Empty" : sorted));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1.Add 2.Remove 3.Search 4.All 5.Sorted 6.Exit");
            switch (sc.nextLine().trim()) {
                case "1" -> { System.out.print("Movie: "); addMovie(sc.nextLine()); }
                case "2" -> { System.out.print("Watched: "); removeWatched(sc.nextLine()); }
                case "3" -> { System.out.print("Search: "); searchMovie(sc.nextLine()); }
                case "4" -> displayAll();
                case "5" -> displaySorted();
                case "6" -> { sc.close(); return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}

