class Main {
    public static void main(String[] args) {
        // --- Test Cases 1–5 ---

        // Create a new Snake object: size=3, start=(5,5), direction=RIGHT
        Snake snake = new Snake(3, 5, 5, "RIGHT");

        // Initialize body and direction variables using accessor methods
        String body      = snake.bodyToString();
        String direction = snake.getDirection();

        System.out.println("=== Test Case 1: Initial State ===");
        System.out.println("Initial Body: " + body);
        System.out.println("Initial Direction: " + direction);

        // Test Case 2: Modify direction to DOWN
        snake.setDirection("DOWN");
        direction = snake.getDirection();

        System.out.println("\n=== Test Case 2: Modifying Direction ===");
        System.out.println("New Direction: " + direction);

        // Test Case 3: Move the snake
        snake.move();
        body = snake.bodyToString();

        System.out.println("\n=== Test Case 3: Moving Snake ===");
        System.out.println("Body after moving: " + body);

        // Test Case 4: Grow the snake
        snake.grow();
        body = snake.bodyToString();

        System.out.println("\n=== Test Case 4: Growing Snake ===");
        System.out.println("Body after growing: " + body);

        // Test Case 5: Prevent turning back on itself (UP while going DOWN)
        snake.setDirection("UP");
        direction = snake.getDirection();

        System.out.println("\n=== Test Case 5: Prevent Turning Back on Itself ===");
        System.out.println("Attempted UP while going DOWN. Direction remains: " + direction);

        // --- Test Cases 6–9 ---

        // Test Case 6: New snake, size=4, start=(2,2), direction=UP
        Snake snake2 = new Snake(4, 2, 2, "UP");
        body      = snake2.bodyToString();
        direction = snake2.getDirection();

        System.out.println("\n=== Test Case 6: Moving in Different Directions ===");
        System.out.println("Body: " + body);
        System.out.println("Direction: " + direction);

        // Test Case 7: Change to LEFT, move and grow
        snake2.setDirection("LEFT");
        direction = snake2.getDirection();
        snake2.grow();
        body = snake2.bodyToString();

        System.out.println("\n=== Test Case 7: Growing and Changing Direction ===");
        System.out.println("Body after moving and growing: " + body);
        System.out.println("Direction: " + direction);

        // Test Case 8: Grow again
        snake2.grow();
        body = snake2.bodyToString();

        System.out.println("\n=== Test Case 8: Growing Multiple Times ===");
        System.out.println("Body after growing: " + body);

        // Test Case 9: Change to LEFT (already LEFT, no change), move
        snake2.setDirection("LEFT");
        snake2.move();
        body = snake2.bodyToString();

        System.out.println("\n=== Test Case 9: Moving after Changing Direction ===");
        System.out.println("Body after moving: " + body);

        // Demonstrate encapsulation: direct access to body/direction fields is not allowed
        System.out.println("\n=== Encapsulation Demo ===");
        System.out.println("Direct access to body and direction fields is prevented (private).");
        System.out.println("All interactions go through public accessor/mutator methods.");
    }
}
