public abstract class MonteurPizza {

    protected Pizza pizza;

    public Pizza getPizza() {
        pizza = new Pizza();

        monterPate();
        monterSauce();
        monterGarniture();

        return pizza;
    }

    public abstract void monterPate();

    public abstract void monterSauce();

    public abstract void monterGarniture();
}