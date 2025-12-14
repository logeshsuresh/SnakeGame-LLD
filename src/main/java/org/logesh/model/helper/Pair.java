package org.logesh.model.helper;

import lombok.Data;

@Data
public class Pair<R, T> {
    private R first;
    private T second;
    public Pair(R first, T second) {
        this.first = first;
        this. second = second;
    }
}
