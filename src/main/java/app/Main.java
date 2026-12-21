package app;

import decorator.ChocolateDecorator;
import decorator.Coffee;
import decorator.MilkDecorator;
import decorator.SimpleCoffee;
import decorator.WhippedCreamDecorator;
import singleton.AppConfig;

public class Main {
    public static void main(String[] args) {
        AppConfig.getInstance().displaySettings();

        Coffee coffee = new WhippedCreamDecorator(
                new ChocolateDecorator(
                        new MilkDecorator(new SimpleCoffee())));
        System.out.println(coffee.getDescription() + " - $" + coffee.getCost());
    }
}
