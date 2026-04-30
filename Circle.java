public class Circle extends Shapes{


 public Circle(int radius){
this.radius=radius;
}
private int radius;
public final double PI=3.14;


public void draw(){

System.out.println("Drawing circle ");
}

public void area(){
System.out.println("Area of Circle ");
System.out.println(PI*radius*radius);
}






}