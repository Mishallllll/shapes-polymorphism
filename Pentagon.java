public class Pentagon extends Shapes{


public Pentagon(int heigth,int width){
this.heigth=heigth;
this.width=width;
}


private int heigth;
private int width;

public void draw(){

System.out.println("Drawing Pentagon ");
}



public void area(){
System.out.println("Area of Pentagon");
System.out.println(5/2* heigth*width);
}






}