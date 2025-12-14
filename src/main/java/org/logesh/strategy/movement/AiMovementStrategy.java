package org.logesh.strategy.movement;

import org.logesh.model.helper.Pair;

public class AiMovementStrategy implements MovementStrategy {

    @Override
    public Pair<Integer, Integer> getNextPosition(Pair<Integer, Integer> currentPosition, String direction) {
        return currentPosition;
    }

}
