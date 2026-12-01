package factory.abstractFactory;

public class ProduitA {
    public abstract void methodeA();
}

public class ProduitA1 extends ProduitA{
    public void methodeA() {
        System.out.println("ProduitA1.methodeA()");
    }
}

public class ProduitA2 extends ProduitA{
    public void methodeA() {
        System.out.println("ProduitA2.methodeA()");
    }
}
