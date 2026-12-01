package construction.Singleton;

public class TestSingleton {

    public static void main(String[] args) {

        int som = Singleton.getInstance(2, 5).somme(2, 5);

        System.out.println("La somme est : " + som);

        Singleton s1 = Singleton.getInstance(8, 3);
        s1.affiche();

        Singleton s2 = Singleton.getInstance(16, 19);
        s2.affiche();

        // Check whether both variables refer to the same object
        System.out.println("Est-ce la meme instance ? " + (s1 == s2));
    }
}