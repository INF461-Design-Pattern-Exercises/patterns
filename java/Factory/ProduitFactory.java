package factory;

public class ProduitFactory {
    public Produit getProduit(){
        return createProduit();

    }
    protected abstract Produit createProduit();
}
public class ProduitFactoryA extends ProduitFactory {
    protected Produit createProduit(){
        Produit produit=null;
        produit=new ProduitA();
        return produit;
        }
    }


public class ProduitFactoryB extends ProduitFactory {
    protected Produit createProduit(){
        Produit produit=null;
        produit=new ProduitB();
        return produit;
        }
    }


    public class ProduitFactoryC extends ProduitFactory {
    protected Produit createProduit(){
        Produit produit=null;
        produit=new ProduitC();
        return produit;
        }
    }
