package org.logesh.strategy.movement;

import org.logesh.model.helper.Pair;

public interface MovementStrategy {
    Pair<Integer, Integer> getNextPosition(Pair<Integer, Integer> currentPosition, String direction);
}
