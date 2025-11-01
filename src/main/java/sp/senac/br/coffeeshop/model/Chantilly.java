package sp.senac.br.coffeeshop.model;

public class Chantilly extends CoffeeDecorator {

    public Chantilly(Coffee coffee) {
        super(coffee);
    }

    public String getName() {
        if (coffee == null) return "Chantilly";
        return coffee.getName() + ", com chantilly";
    }

    public String getDescription() {
        if (coffee == null) return "Chantilly";
        return coffee.getDescription() + ", com chantilly";
    }

    public double getPrice() {
        if (coffee == null) return 2.99;
        return coffee.getPrice() + 2.99;
    }

    public String getImageUrl() {
        if (coffee == null) return "chantilly";
        return coffee.getImageUrl() + "-" + "chantilly";
    }
}
