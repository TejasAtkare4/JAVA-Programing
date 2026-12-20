public class enums {
  public static void main(String[] args) {
    Direction d = Direction.east;
    System.out.println(d.getdegree());
  }  
}

enum Direction{
    east(90),
    west(270),
    north(0),
    south(180) ;
    public int degree ;
    Direction(int degree){
        this.degree = degree ;
    }
    public int getdegree(){
        return degree ;
    }

}