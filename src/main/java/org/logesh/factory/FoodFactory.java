package org.logesh.factory;

import org.logesh.model.food.BonusFood;
import org.logesh.model.food.FoodItem;
import org.logesh.model.food.NormalFood;

public class FoodFactory {

    public static FoodItem createFood(int[] position, String type) {
        if ("bonus".equalsIgnoreCase(type)) {
            return new BonusFood(position[0], position[1]);
        }
        return new NormalFood(position[0], position[1]);
    }

}
