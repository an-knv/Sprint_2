package edu.pracktikum.sprint2.model;

import edu.pracktikum.sprint2.model.constants.Discount;

public class Meat extends Food {

    public Meat(int amount, int price) {
        super(amount, price, false);
    }

    @Override
    public double getDiscount() {
        return Discount.WITHOUT_DISCOUNT;
    }
}
