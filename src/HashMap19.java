import java.util.HashMap;

public class HashMap19 {
    public static void main(String[] args) {
        HashMap<String, Integer> people = new HashMap<>();  // create hashmap

        people.put("Honey", 27);
        people.put("Abc", 25);
        people.put("Pqr", 30);

        System.out.println("Ages of people:");
        for (int age : people.values()) {    // for each loop
            System.out.println(age);
        }
    }

}
