import java.util.*;

public class maximum {
    public static void main(String[] args){
        ArrayList<Integer> a1 = new ArrayList<>();
        a1.add(45);
        a1.add(85);
        a1.add(12);
        a1.add(28);
        a1.add(34);
        System.out.println("Array :"+a1);

        int Max = Collections.max(a1);
        System.out.println("Maximum value in this array :"+ Max);
    }
}
