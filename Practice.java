class a{
    void name(){} ;
}
class b extends a{
    @Override 
    void name(){System.out.println("b");}
}


class Practice{
    public static void main(String[] args){
        b c = new b() ; 
        c.name();
        a d= new b() ;
        d.name();
    }
}