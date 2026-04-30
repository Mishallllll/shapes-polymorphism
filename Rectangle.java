public class Rectangle extends Shapes{

private int length;
private int width;

public Rectangle (int length, int width){
this. length = length;
this. width = width;
}

@Override
public void draw(){

System.out.println("Drawing rectangle ");
}

public void area(){
System.out.println("Area of rectangle ");
System.out.println(length*width);
}






}