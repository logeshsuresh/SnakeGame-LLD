package org.logesh.model.food;

import lombok.Data;

@Data
public class Food {

    private int[][] foodPositions;
    private int currentFoodIndex;

    public Food(int[][] foodPositions) {
        this.foodPositions = foodPositions;
        this.currentFoodIndex = 0;
    }

    public boolean ateFood(int row, int col) {
        return (this.currentFoodIndex < this.foodPositions.length) && (this.foodPositions[this.currentFoodIndex][0] == row) && (this.foodPositions[this.currentFoodIndex][1] == col);
    }

    public void incrementFoodIndex() {
        this.currentFoodIndex++;
    }

}
