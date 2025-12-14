package org.logesh.model.food;

import lombok.Getter;

@Getter
public abstract class FoodItem {

    protected int row, column;
    protected int points;

    public FoodItem(int row, int column) {
        this.row = row;
        this.column = column;
    }

}
