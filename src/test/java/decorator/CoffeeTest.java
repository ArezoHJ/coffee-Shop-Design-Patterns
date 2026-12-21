package decorator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CoffeeTest {
    private static final double DELTA = 0.001;

    @Test
    void simpleCoffeeHasExpectedPriceAndDescription() {
        Coffee coffee = new SimpleCoffee();

        assertEquals(2.00, coffee.getCost(), DELTA);
        assertEquals("Simple Coffee", coffee.getDescription());
    }

    @Test
    void milkIncreasesThePrice() {
        Coffee coffee = new MilkDecorator(new SimpleCoffee());

        assertEquals(2.50, coffee.getCost(), DELTA);
        assertEquals("Simple Coffee, milk", coffee.getDescription());
    }

    @Test
    void chocolateIncreasesThePrice() {
        Coffee coffee = new ChocolateDecorator(new SimpleCoffee());

        assertEquals(2.75, coffee.getCost(), DELTA);
        assertEquals("Simple Coffee, chocolate", coffee.getDescription());
    }

    @Test
    void multipleDecoratorsCombineTheirPricesAndDescriptions() {
        Coffee coffee = new WhippedCreamDecorator(
                new ChocolateDecorator(
                        new MilkDecorator(new SimpleCoffee())));

        assertEquals(3.95, coffee.getCost(), DELTA);
        assertEquals(
                "Simple Coffee, milk, chocolate, whipped cream",
                coffee.getDescription());
    }
}
