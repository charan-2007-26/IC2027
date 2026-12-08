import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class task_11 {
    
    public static void main(String[] args) {
        Map<String,Integer> Marks=new HashMap<>();
        Marks.put("Charan", 100);
        Marks.replace("Charan", 99);
        Marks.put("Cherry", 69);
        Marks.put("dhanush", 90);
        Marks.put("praveen", 30);
        Marks.put("madhan", 70);
        System.out.println(Marks);
        System.out.println(Marks.get("Charan"));
        int highest=Collections.max(Marks.values());
        System.out.println("Highest Marks: "+highest );
        System.out.println(Marks.values());
        System.out.println(Marks.keySet());
        

        for (Map.Entry<String, Integer> entry : Marks.entrySet()) {
    if (entry.getValue() >35) {
        System.out.println(entry.getKey() + " Passed");
    }else{
        System.out.println(entry.getKey() + " Failed");
    }
}


    }
}
