package org.logesh.strategy.movement;

import org.logesh.model.helper.Pair;

public class HumanMovementStrategy implements MovementStrategy {

    @Override
    public Pair<Integer, Integer> getNextPosition(Pair<Integer, Integer> currentPosition, String direction) {
        int row = currentPosition.getFirst();
        int col = currentPosition.getSecond();
        return switch (direction)  {
            case "U" ->  new Pair<>(row - 1, col);
            case "D" -> new Pair<>(row + 1, col);
            case "L" -> new Pair<>(row, col - 1);
            case "R" -> new Pair<>(row, col + 1);
            default -> currentPosition;
        };
    }

}
