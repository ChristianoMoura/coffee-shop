package sp.senac.br.coffeeshop.model;

public class Milk extends CoffeeDecorator {

    public Milk(Coffee coffee) {
        super(coffee);
    }

    public String getName() {
        if (coffee == null) return "leite";
        return coffee.getName() + ", com leite";
    }

    public String getDescription() {
        if (coffee == null) return "Leite";
        return coffee.getDescription() + ", com leite";
    }

    public double getPrice() {
        if (coffee == null) return 1.0;
        return coffee.getPrice() + 1.0;
    }

    public String getImageUrl() {
        if (coffee == null) return "milk";
        return coffee.getImageUrl() + "-" + "milk";
    }
}
