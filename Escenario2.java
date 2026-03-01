import java.util.TreeSet;

public class Tournament {

    public static void main(String[] args) {
        TreeSet<String> players = new TreeSet<>();

        players.add("Carlos");
        players.add("Ana");
        players.add("Luis");

        System.out.println(players.contains("Ana"));

        for (String name : players) {
            System.out.println(name);
        }
    }
}