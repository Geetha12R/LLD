import java.awt.Point;
import java.util.*;

public class Snake{

  private String direction;
  private ArrayList<Point> body;
  public Snake(){
    direction = "RIGHT";
    body = new ArrayList<Point>();
    body.add(new Point(0,0));    
  }


  
}