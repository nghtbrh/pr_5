package university.university;

import java.util.ArrayList;
import java.util.List;

public class Menu {
    protected List<String> dishes = new ArrayList<>();
    protected List<Double> prices = new ArrayList<>();

    public void addDish(String dish, double price) {
        dishes.add(dish);
        prices.add(price);
    }

    public void showMenu() {
        System.out.println("Menu.showMenu() - всього страв: " + dishes.size());
    }

    @Override
    public String toString() {
        return "Menu{" + dishes.size() + " страв}";
    }
}

