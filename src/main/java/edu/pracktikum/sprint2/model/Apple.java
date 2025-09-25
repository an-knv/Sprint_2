package edu.pracktikum.sprint2.model;

import edu.pracktikum.sprint2.model.constants.Colour;
import edu.pracktikum.sprint2.model.constants.Discount;

public class Apple extends Food {
    private String colour;
    public Apple(int amount, double price, String colour) {
        super(amount, price, true);
        this.colour = colour;
    }

    @Override
    public double getDiscount() {
        if (this.colour.equals(Colour.RED)) {
            return Discount.DISCOUNT_RED_APPLE;
        } else {
            return Discount.WITHOUT_DISCOUNT;
        }
    }
}