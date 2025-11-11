import java.util.ArrayList;

public class CompareTwoArrayList20 {
    public static void main(String[] args) {
        ArrayList<String> c1 = new ArrayList<String>();   // first arraylist
        c1.add("Red");
        c1.add("Green");
        c1.add("Black");
        c1.add("White");
        c1.add("Pink");

        ArrayList<String> c2 = new ArrayList<String>();  // second arraylist
        c2.add("Red");
        c2.add("Green");
        c2.add("Black");
        c2.add("Pink");

        ArrayList<String> result = new ArrayList<String>();
        for (String color : c1) {        // for if else loop
            if (c2.contains(color)) {
                result.add(color + " : Yes");
            } else {
                result.add(color + " : No");
            }
        }

        System.out.println("Comparison result between c1 and c2:");   //display result
        for (String res : result) {
            System.out.println(res);
        }

    }
}
