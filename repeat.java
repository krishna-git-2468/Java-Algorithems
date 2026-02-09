import java.util.*;

public class repeat {
    public static void main(String[] args){
        ArrayList<Integer> a1 = new ArrayList<>();
        a1.add(45);
        a1.add(85);
        a1.add(45);
        a1.add(28);
        a1.add(45);
        System.out.println("Array :"+a1);

        int freq = Collections.frequency(a1, 45);
        System.out.println("how many times come :"+freq);
    }
}

