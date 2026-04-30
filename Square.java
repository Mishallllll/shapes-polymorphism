public class Square extends Shapes{

private int length;
private int width;

public Square(int length, int width){
this.length = length;
this.width = width;
}

public void draw(){

System.out.println("Drawing Square ");
}

public void area(){
System.out.println("Area of Square ");
System.out.println( length*width);
}






}