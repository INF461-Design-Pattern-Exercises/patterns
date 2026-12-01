public class Client {

    public static void main(String[] args) {

        System.out.println("bonjour le monde");

        FabriqueProduit fabriqueproduit =
            new FabriqueProduit();

        Produit produit = null;

        produit = fabriqueproduit.createProduit(
            FabriqueProduit.typeA
        );
        produit.methodeproduit();

        produit = fabriqueproduit.createProduit(
            FabriqueProduit.typeB
        );
        produit.methodeproduit();

        produit = fabriqueproduit.createProduit(
            FabriqueProduit.typeC
        );
        produit.methodeproduit();

        String d = "D";

        produit = fabriqueproduit.createProduit(d);
        produit.methodeproduit();
    }
}