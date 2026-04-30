public class Demo{

public static void main(String[] args){


Shapes s1 =new Circle(62);
Shapes s2 = new Rectangle(45,33);
Shapes s3 = new Square(22,22);
Shapes s4 = new Pentagon(2,11);



 Shapes[] list= new Shapes[4];
list[0]=s1;
list[1]=s2;
list[2]=s3;
list[3]=s4;


System.out.println("--------------------------------------------------------------------------------------------");

Util.drawshapes(list);
System.out.println("--------------------------------------------------------------------------------------------");
Util.moveshapes(list);
System.out.println("--------------------------------------------------------------------------------------------");
Util.showarea(list);



System.out.println("--------------------------------------------------------------------------------------------");

for(Shapes s: list){
if(s instanceof Circle)
s.moveright(s,10);
}
  
System.out.println("--------------------------------------------------------------------------------------------");
for(Shapes s: list){
if(s instanceof Square){
System.out.println(s.getClass().getSimpleName());
s.moveright(s,10);
   }
}
 System.out.println("--------------------------------------------------------------------------------------------"); 

Util.overlapping(list);
}

}























