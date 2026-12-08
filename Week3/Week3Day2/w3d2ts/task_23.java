import java.util.ArrayList;
import java.util.Iterator;

public class task_23 {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Alex");
        names.add("Bailey");
        names.add("Casey");
        names.add("Drew");

        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) {
            String name = iterator.next();
            if (name.startsWith("B")) {
                iterator.remove();
            }
        }

        System.out.println("Names after iterator removal: " + names);
    }
}
