package factory;

public class Client {
    public static void main (String[] args) {

        System.out.println("............Method 2: Abstract Factory...........");
        ProduitFactory produitfactoryA=new ProduitFactoryA();
        ProduitFactory produitfactoryB=new ProduitFactoryB();
        ProduitFactory produitfactoryC=new ProduitFactoryC();
        Produit produit=null;

        produit=produitfactoryA.getProduit();
        produit.methodeproduit();

        produit=produitfactoryB.getProduit();
        produit.methodeproduit();

         produit=produitfactoryC.getProduit();
        produit.methodeproduit();
    }
}
