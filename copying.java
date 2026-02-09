import java.util.*;

public class copying {
    public static void main(String[] args){
        ArrayList<Integer> a1 = new ArrayList<>();
        a1.add(45);
        a1.add(85);
        a1.add(12);
        a1.add(28);
        a1.add(34);

        ArrayList<Integer> a2 = new ArrayList<>();

        // Pre-fill a2 with dummy values
        for(int i = 0; i < a1.size(); i++){
            a2.add(0);
        }

        Collections.copy(a2, a1);

        System.out.println("Original: " + a1);
        System.out.println("Copied: " + a2);
    }
}
