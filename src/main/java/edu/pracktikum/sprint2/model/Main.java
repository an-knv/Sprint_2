package edu.pracktikum.sprint2.model;

import edu.pracktikum.sprint2.model.constants.Colour;
import edu.pracktikum.sprint2.model.service.ShoppingCart;

public class Main {
    public static void main(String[] args) {

        Food [] product = new Food[]{
                new Meat(5, 100),
                new Apple(10, 50, Colour.RED),
                new Apple(8, 60, Colour.GREEN)
        };
        ShoppingCart cart = new ShoppingCart(product);
        System.out.println(cart.getTotalPrice());
        System.out.println(cart.getTotalPriceWithDiscount());
        System.out.println(cart.getTotalVegetarianPrice());
    }
}
