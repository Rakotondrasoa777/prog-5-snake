package entity;

import entity.Food;
import entity.Position;

import java.util.List;

public class Renderer {

    private static final char WALL = 'X';
    private static final char SNAKE = '#';
    private static final char FOOD = '*';

    public String render(int height, int width, Food food, List<Position> snake) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {

                Position p = new Position(i, j);

                if (p.equals(food.getPosition())) {
                    sb.append(FOOD);
                    continue;
                }

                boolean isSnake = false;
                for (Position s : snake) {
                    if (s.equals(p)) {
                        sb.append(SNAKE);
                        isSnake = true;
                        break;
                    }
                }
                if (isSnake) continue;

                if (i == 0 || j == 0 || i == height - 1 || j == width - 1)
                    sb.append(WALL);
                else
                    sb.append(" ");
            }
            sb.append("\n");
        }

        return sb.toString();
    }

    public void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
