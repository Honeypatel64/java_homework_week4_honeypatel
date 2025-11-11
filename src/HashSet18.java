import java.util.HashSet;

public class HashSet18 {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();  // create hashset

        set.add(4);     // 4,7,8 numbers for set
        set.add(7);
        set.add(8);

        for (int i = 1; i <= 10; i++) {    //for and if else loop
            if (set.contains(i)) {
                System.out.println(i + " is in the set.");
            } else {
                System.out.println(i + " is not in the set.");
            }
        }
    }
}
