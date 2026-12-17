import java.util.List;

public class Helpers {
    public static void main(String[] args) {
//        String s = "string1";
//        String s2 = "string1";
//
//        System.out.println(s + " " + s2);
//        System.out.println("Are they the same? = " + s.equals(s2));
//
//
//        String strNum = "123";
//        int parsed = Integer.parseInt(strNum);
//        Object obj = parsed;
//        System.out.println(obj.getClass().getSimpleName());


        List<String> names = List.of("Alice", "Bob", "Charlie");

        // Print each item (Consumer)
        // names.forEach(name -> System.out.println(name));
        names.forEach(System.out::println);

        // Filter and collect (Predicate)
        List<String> shortNames = names.stream()
                .filter(name -> name.length() <= 4)
                .toList();
        System.out.println(shortNames);
    }
}
