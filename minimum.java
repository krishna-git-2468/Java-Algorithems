import java.util.*;

public class minimum {
    public static void main(String[] args){
        ArrayList<Integer> a1 = new ArrayList<>();
        a1.add(45);
        a1.add(85);
        a1.add(12);
        a1.add(28);
        a1.add(34);
        System.out.println("Array :"+a1);

        int Min = Collections.min(a1);
        System.out.println("Minimum value in this array :"+ Min);
    }
}
