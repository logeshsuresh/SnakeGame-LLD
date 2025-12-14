package org.logesh.model.game;

import lombok.Data;
import org.logesh.model.helper.Pair;
import org.logesh.model.board.GameBoard;
import org.logesh.model.food.Food;
import org.logesh.model.snake.Snake;
import org.logesh.strategy.movement.HumanMovementStrategy;
import org.logesh.strategy.movement.MovementStrategy;

@Data
public class SnakeGame {

    private final GameBoard gameBoard;
    private final Snake snake;
    private final Food food;
    private MovementStrategy movementStrategy;
    private int score;

    public SnakeGame(int width, int height, int[][] food) {
        this.gameBoard = GameBoard.getInstance(width, height);
        this.food = new Food(food);
        this.snake = new Snake();
        this.movementStrategy = new HumanMovementStrategy();
    }

    public int move(String direction) {
        Pair<Integer, Integer> currentHead = this.snake.getBody().peekFirst();
        Pair<Integer, Integer> currentTail = this.snake.getBody().getLast();
        Pair<Integer, Integer> newHead = this.movementStrategy.getNextPosition(currentHead, direction);
        int newHeadRow = newHead.getFirst();
        int newHeadCol = newHead.getSecond();
        if (crossesBoundary(newHeadRow, newHeadCol) || this.snake.bitesItself(newHead, currentTail)) {
            return -1;
        }
        if (this.food.ateFood(newHeadRow, newHeadCol)) {
            this.food.incrementFoodIndex();
        } else {
            this.snake.getBody().pollLast();
            this.snake.getPositionMap().remove(currentTail);
        }
        this.snake.getBody().addFirst(newHead);
        this.snake.getPositionMap().put(newHead, true);
        return this.snake.getSnakeSize();
    }

    private boolean crossesBoundary(int row, int col) {
        return row < 0
                || row >= gameBoard.getHeight()
                || col < 0
                || col >= gameBoard.getWidth();
    }

}
