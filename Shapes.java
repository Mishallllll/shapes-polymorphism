abstract class Shapes{

private int x;
private int y;


public abstract void area();
public abstract void draw();

public int getX(){
return x;}



public int getY(){
return y;}

public void setx(int x){
this.x=x;
}

public void sety(int y){
this.y=y;
}

public static void erase(){
System.out.println("Shape erased");
}

public void moveleft(Shapes s, int newX){
s.erase();
s.x=s.x-newX;
s.draw();
}

public void moveright(Shapes s, int newX){
System.out.println("before moving:" + s.x);
s.erase();
s.x = s.x+newX;
System.out.println("after moving :" + s.x);
s.draw();
}



}