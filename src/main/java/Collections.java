import java.util.*;

public class Collections {
    public static void main(String[] args){
//        List<String> names = new ArrayList<>();
//        names.add("Bob");
//        names.add("Ana");
//        names.add("Bob");
//
//        System.out.println(names);        // [Bob, Ana, Bob]
//        System.out.println(names.get(1)); // Ana
//
//        Set<String> unique = new HashSet<>();
//        unique.add("Bob");
//        unique.add("Ana");
//        unique.add("Bob");                // ignored
//
//        System.out.println(unique);       // [Bob, Ana] (order not guaranteed)

        Map<String, Integer> ages = new HashMap<>();
        ages.put("Bob", 30);
        ages.put("Ana", 25);

        System.out.println(ages.get("Ana"));   // 25

    }
}

