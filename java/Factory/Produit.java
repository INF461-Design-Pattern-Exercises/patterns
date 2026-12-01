package factory;

public abstract class Produit {
    public void methodeproduit();

}
public class ProduitA extends Produit {
public void methodeproduit(){
    System.out.println("je suis un produit de type A");
    System.out.println("produitA.methodeproduit()");
}
    
}


public class ProduitB extends Produit {
public void methodeproduit(){
    System.out.println("je suis un produit de type B");
    System.out.println("produitB.methodeproduit()");
}
    
}


public class ProduitC extends Produit {
public void methodeproduit(){
    System.out.println("je suis un produit de type C");
    System.out.println("produitC.methodeproduit()");
}
    
}