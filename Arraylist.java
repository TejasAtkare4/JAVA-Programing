import java.util.ArrayList;
import java.util.Collections;

public class Arraylist {
    public static void main(String[] args) {
        ArrayList<Integer>a = new ArrayList<>() ;
        a.add(10) ;
        a.add(9) ;
        a.add(1) ;
        a.add(5) ;
        a.add(0) ;
        System.out.println(a); 
        Collections.sort(a);
        System.out.println(a); 

    }
}