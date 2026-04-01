import java.awt.Point;
import java.util.*;

public class Snake{

  private String direction;
  private ArrayList<Point> body;
  public Snake(int startX, int startY, String startDirection, int size){
    direction = startDirection;
    body = new ArrayList<Point>();

    //grow the snake to the given size
    for(int i=0;i<size;i++){
      if(startDirection.equals("RIGHT"))
      body.add(new Point(startX-i,startY));
      if(startDirection.equals("LEFT"))
        body.add(new Point(startX+i,startY));
      if(startDirection.equals("UP"))
        body.add(new Point(startX,startY-i));
      if(startDirection.equals("DOWN"))
        body.add(new Point(startX,startY+i));
    }
    body.add(new Point());    
  }
 public void grow(){
   Point tail = body.get(body.size()-1);
   if(this.direction.equals("RIGHT"))
     body.add(new Point(tail.x+1,tail.y));
     if(startDirection.equals("LEFT"))
       body.add(new Point(tail.x-1,tail.y));
     if(startDirection.equals("UP"))
       body.add(new Point(tail.x,tail.y+1));
     if(startDirection.equals("DOWN"))
       body.add(new Point(tail.x,tail.y-1));
 }
  public changeDirection(String newDirection){
    if((direction.equals("UP") && newDirection.equals("DOWN")) ||
       (direction.equals("DOWN") && newDirection.equals("UP")) ||
       (direction.equals("RIGHT") && newDirection.equals("LEFT")) ||
       (direction.equals("LEFT") && newDirection.equals("RIGHT"))){
      System.out.println("Invalid direction change");
       }
    else{
      Point head = body.get(0);
      if(startDirection.equals("RIGHT"))
        body.add(new Point(startX-i,startY));
        if(startDirection.equals("LEFT"))
          body.add(new Point(startX+i,startY));
        if(startDirection.equals("UP"))
          body.add(new Point(startX,startY-i));
        if(startDirection.equals("DOWN"))
          body.add(new Point(startX,startY+i));
    }
      
  }

  
}