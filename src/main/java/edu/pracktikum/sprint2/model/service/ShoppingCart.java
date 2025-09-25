package edu.pracktikum.sprint2.model.service;

import edu.pracktikum.sprint2.model.Food;

public class ShoppingCart {
    private final Food[] product;

    public ShoppingCart(Food[] product) {
        this.product = product;
    }
    public double getTotalPrice() {
        double res = 0;
        for (Food product : this.product) {
            res += (product.getPrice() * product.getAmount());
        }
        return res;
    }

    public double getTotalPriceWithDiscount() {
        double res = 0;
        for (Food product : this.product) {
            res += (product.getAmount() * product.getPrice() * (100 - product.getDiscount()) / 100);
        }
        return res;
    }

    public double getTotalVegetarianPrice() {
        double res = 0;
        for (Food product : this.product) {
            if (product.getIsVegetarian()) {
                res += (product.getPrice() * product.getAmount());
            }
        }
        return res;
    }
}


