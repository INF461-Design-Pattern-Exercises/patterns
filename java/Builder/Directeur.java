public class Directeur {

    public Pizza construirePizzaPiquante() {

        MonteurPizza pizza =
            new MonteurPizzaPiquante();

        return pizza.getPizza();
    }

    public Pizza construirePizzaReine() {

        MonteurPizza pizza =
            new MonteurPizzaReine();

        return pizza.getPizza();
    }
}