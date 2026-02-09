import java.util.*;

public class disjointArray {
    public static void main(String[] args){
        ArrayList<Integer> a1 = new ArrayList<>();
        a1.add(45);
        a1.add(85);
        a1.add(12);
        a1.add(28);
        a1.add(34);

        ArrayList<Integer> a2 = new ArrayList<>();
        for(int i=10;i<=50;i+=10){
            a2.add(i);
        }

        System.out.println("Array 1: " + a1);
        System.out.println("Array 2: " + a2);

        boolean dis = Collections.disjoint(a1,a2);
        System.out.println(dis);
    }
}

