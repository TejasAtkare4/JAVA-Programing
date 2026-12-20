class account{
    private  int balance =1000 ;

    int getbal(){
        return  balance ;
    }
    void withdraw(int a){
        balance = balance - a ;
    }
    void deposite(int b ){
        balance = balance + b ;
    }
   
}


public class bank {
   public static void main(String[] args){
    account a = new account() ;
    System.out.println(a.getbal());
    a.deposite(100);
    System.out.println(a.getbal());
    a.withdraw(100);
    }
}
