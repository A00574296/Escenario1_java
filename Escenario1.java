import java.util.LinkedList;

public class Escenario1 {

    public static void addCustomer(LinkedList<String> waitlist, String name) {
        waitlist.addLast(name);
    }

    public static String removeFirstInLine(LinkedList<String> waitlist) {
        return waitlist.removeFirst();
    }

    public static void removeCustomer(LinkedList<String> waitlist, String name) {
        waitlist.remove(name);
    }

    public static int getPosition(LinkedList<String> waitlist, String name) {
        return waitlist.indexOf(name) + 1; 
    }

    public static void main(String[] args) {
        LinkedList<String> waitlist = new LinkedList<>();
        addCustomer(waitlist, "Lili");
        addCustomer(waitlist, "Diana");
        addCustomer(waitlist, "Sofi");
        addCustomer(waitlist, "Leo");

        System.out.println("waitlist: " + waitlist);
        System.out.println("Position of Lili: " + getPosition(waitlist, "Diana"));
        String nextCustomer = removeFirstInLine(waitlist);
        System.out.println("Now seating: " + nextCustomer);
        removeCustomer(waitlist, "Sofi");
        System.out.println("waitlist: " + waitlist);
    }
}