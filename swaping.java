import java.util.*;
public class swaping {
    public static void main(String[] args){
        ArrayList <Integer> a1 = new ArrayList<>();
        a1.add(45);
        a1.add(85);
        a1.add(12);
        a1.add(28);
        a1.add(34);
        System.out.println("This is the Array :"+a1);
        Collections.swap(a1,2,0);
        System.out.println("After swaping Array :"+ a1);
    }
}
