import java.util.HashMap;

public class task_16 {
    public static void main(String[] args) {
        HashMap<String,Integer> Contacts=new HashMap<>();
        Contacts.put("charan", 773097545);
        Contacts.put("nagaraju", 886715883);
        Contacts.put("nagamma", 950212661);
        Contacts.put("raju", 950526177);
        Contacts.put("rekha", 997788545);
        System.out.println(Contacts.get("charan"));
        System.out.println(Contacts.get("rekha"));
        Contacts.replace("rekha", 654354321);
        Contacts.replace("charan", 987654321);
        System.out.println(Contacts.get("charan"));
        System.out.println(Contacts.get("rekha"));
        Contacts.remove("raju");
        Contacts.remove("charan");
        System.out.println(Contacts);




    }
}
