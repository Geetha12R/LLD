import java.util.ArrayList;
import java.util.List;

public class Snake {
    private List<int[]> body;
    private String direction;

    public Snake(int size, int startX, int startY, String startDirection) {
        body = new ArrayList<>();
        direction = startDirection;

        int dx = 0, dy = 0;
        switch (startDirection) {
            case "RIGHT": dx = -1; break;
            case "LEFT":  dx =  1; break;
            case "UP":    dy = -1; break;
            case "DOWN":  dy =  1; break;
        }

        for (int i = 0; i < size; i++) {
            body.add(new int[]{startX + i * dx, startY + i * dy});
        }
    }

    public List<int[]> getBody() {
        return body;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String newDirection) {
        if (direction.equals("UP")    && newDirection.equals("DOWN"))  return;
        if (direction.equals("DOWN")  && newDirection.equals("UP"))    return;
        if (direction.equals("LEFT")  && newDirection.equals("RIGHT")) return;
        if (direction.equals("RIGHT") && newDirection.equals("LEFT"))  return;
        direction = newDirection;
    }

    public void move() {
        int[] newHead = computeNewHead();
        body.add(0, newHead);
        body.remove(body.size() - 1);
    }

    public void grow() {
        int[] newHead = computeNewHead();
        body.add(0, newHead);
    }

    private int[] computeNewHead() {
        int[] head = body.get(0);
        int x = head[0];
        int y = head[1];
        switch (direction) {
            case "RIGHT": x++; break;
            case "LEFT":  x--; break;
            case "UP":    y++; break;
            case "DOWN":  y--; break;
        }
        return new int[]{x, y};
    }

    public String bodyToString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < body.size(); i++) {
            sb.append("(").append(body.get(i)[0]).append(", ").append(body.get(i)[1]).append(")");
            if (i < body.size() - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
