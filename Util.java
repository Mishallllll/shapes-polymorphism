public class Util{

public static void drawshapes(Shapes[] list){
		for(Shapes s: list)
			s.draw();

			
}



public static void moveshapes(Shapes[] list){
for(Shapes s:list)
s.moveright(s, 10);
}


public static void showarea(Shapes[] list){
for(Shapes s:list)
s.area();
  
 }


public static void overlapping(Shapes[] list){
	for(Shapes i: list){
	 i.getX();
 		 for(Shapes j : list){
  			 j.getX();
      if (i.getX()==(j.getX())){
	System.out.println(i.getClass().getSimpleName());
	System.out.println("Shapes are overlapping");}
    else 
	System.out.println("Shapes are not overlapping");}
}
  
 }


}