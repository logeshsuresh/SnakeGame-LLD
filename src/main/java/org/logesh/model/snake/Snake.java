package org.logesh.model.snake;

import lombok.Getter;
import org.logesh.model.helper.Pair;

import java.util.*;

@Getter
public class Snake {

    private final Deque<Pair<Integer, Integer>> body;
    private final Map<Pair<Integer, Integer>, Boolean> positionMap;

    public Snake() {
        this.body = new LinkedList<>();
        this.positionMap = new HashMap<>();
        Pair<Integer, Integer> initialPosition = new Pair<>(0, 0);
        this.body.offerFirst(initialPosition);
        this.positionMap.put(initialPosition, true);
    }

    public boolean bitesItself(Pair<Integer, Integer> newHead, Pair<Integer, Integer> tail) {
        return this.positionMap.containsKey(newHead) && !(Objects.equals(newHead.getFirst(), tail.getFirst()) && Objects.equals(newHead.getSecond(), tail.getSecond()));
    }

    public int getSnakeSize() {
        return this.body.size() - 1;
    }

}
