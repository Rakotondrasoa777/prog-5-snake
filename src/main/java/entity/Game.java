package com.tp2.refactored;

import entity.*;

public class Game {

    public static final int SCREEN_HEIGHT = 20;
    public static final int SCREEN_WIDTH = 40;
    public static final int TICK_DELAY = 120;

    private final Snake snake = new Snake();
    private final Food food = new Food(SCREEN_HEIGHT, SCREEN_WIDTH);
    private final Renderer renderer = new Renderer();

    private Direction direction = Direction.RIGHT;
    private int score = 0;

    public void start() throws Exception {
        while (true) {
            handleInput();
            update();
            render();
            Thread.sleep(TICK_DELAY);
        }
    }

    private void handleInput() throws Exception {
        if (System.in.available() > 0) {
            char c = (char) System.in.read();
            Direction newDir = direction;

            if (c == 'a') newDir = Direction.LEFT;
            if (c == 'd') newDir = Direction.RIGHT;
            if (c == 'w') newDir = Direction.UP;
            if (c == 's') newDir = Direction.DOWN;

            if (!direction.isOpposite(newDir))
                direction = newDir;
        }
    }

    private void update() {
        Position newHead = snake.getHead().move(direction);

        if (hitsWall(newHead) || snake.hitsItself(newHead)) {
            System.out.println("GAME OVER - SCORE = " + score);
            System.exit(0);
        }

        if (newHead.equals(food.getPosition())) {
            score++;
            snake.grow(newHead);
            food.respawn(SCREEN_HEIGHT, SCREEN_WIDTH);
        } else {
            snake.move(newHead);
        }
    }

    private boolean hitsWall(Position p) {
        return p.row <= 0 || p.row >= SCREEN_HEIGHT - 1 || p.col <= 0 || p.col >= SCREEN_WIDTH - 1;
    }

    private void render() {
        renderer.clearScreen();
        System.out.println(renderer.render(SCREEN_HEIGHT, SCREEN_WIDTH, food, snake.getBody()));
        System.out.println("Score: " + score);
    }
}
