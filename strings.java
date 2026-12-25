import java.lang.String ;
 
 
public class strings {
    public static void  main(String[] args){
        String s1  = "Hellow" ;
        String s2 = "Hellow" ; 
        System.out.println(s1==s2) ; // true 

        String s3  = new String("Hellow") ;
        System.out.println(s1==s3) ; // false 

        String s4 = new String("Hellow") ;
        System.out.println(s3==s4); // false 
        
        System.out.println(s3.equals(s4)); // true 
    } 
}    
 