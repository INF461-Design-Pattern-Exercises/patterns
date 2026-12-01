public class Client1 {

    public static void main(String[] args) {

        Directeur directeur = new Directeur();

        System.out.println(
            "........ Pizza Reine Fabriquee ........"
        );

        directeur.construirePizzaReine().print();

        System.out.println(
            "........ Pizza Piquante Fabriquee ........"
        );

        directeur.construirePizzaPiquante().print();
    }
}