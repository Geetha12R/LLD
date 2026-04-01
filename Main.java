import java.awt.Point;
import java.util.*;

class Main {
      public static void main(String[] args) {
            // Create a new Snake object
            Snake snakeOb = new Snake(5, 5, "RIGHT", 3);
            ; // Test the accessor methods
              // Intialize the body and direction variables here
              // Invoke the methods of snake object here
            ArrayList<Point> body = snakeOb.getBody();
            String direction = snakeOb.getDirection();
            System.out.println("Initial Body: " + body);
            System.out.println("Initial Direction: " + direction);

            // Test modifying the direction
            // Invoke the methods of snake object here
            snakeOb.setDirection("DOWN");
            direction = snakeOb.getDirection();
            System.out.println("New Direction: " + direction);

            // Test moving the snake
            // Invoke the methods of snake object here
            snakeOb.move();
            body = snakeOb.getBody();
            System.out.println("Body after moving: " + body);

            // Test growing the snake
            // Invoke the methods of snake object here
            snakeOb.grow();
            body = snakeOb.getBody();
            System.out.println("Body after growing: " + body);

            // Test 5
            snakeOb.setDirection("UP");
            direction = snakeOb.getDirection();
            System.out.println("New Direction: " + direction);

            // Test 6
            Snake newSnake = new Snake(2, 2, "UP", 4);
            direction = newSnake.getDirection();
            body = newSnake.getBody();
            System.out.println("Initial Direction: " + direction);
            System.out.println("Initial Body: " + body);

            // Test 7
            newSnake.setDirection("LEFT");
            newSnake.grow();
            direction = newSnake.getDirection();
            body = newSnake.getBody();
            System.out.println("New Direction: " + direction);
            System.out.println("Body after growing: " + body);

            // Test 8
            newSnake.grow();
            body = newSnake.getBody();
            System.out.println("Body after growing: " + body);

            // Test 9
            newSnake.setDirection("LEFT");
            newSnake.move();
            direction = newSnake.getDirection();
            body = newSnake.getBody();
            System.out.println("New Direction: " + direction);
            System.out.println("Body after moving: " + body);

            // Try accessing and modifying the body directly (should not be allowed)

            // Try modifying the direction directly (should not be allowed)

      }
}
