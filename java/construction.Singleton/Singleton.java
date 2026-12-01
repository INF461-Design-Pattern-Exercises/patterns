package construction.Singleton;

public class Singleton {

    private static Singleton instance = null;

    public int x;
    public int y;

    // Private constructor
    private Singleton(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Get the Singleton instance
    public static Singleton getInstance(int x, int y) {

        if (instance == null) {
            instance = new Singleton(x, y);
        }

        return instance;
    }

    // Get the existing instance
    public static Singleton getInstance() {

        if (instance == null) {
            instance = new Singleton(0, 0);
        }

        return instance;
    }

    public int somme(int x, int y) {
        return x + y;
    }

    public float moyenne(int x, int y) {
        return (float) somme(x, y) / 2;
    }

    public void affiche() {
        System.out.println(
            "\nJe suis une instance et mes valeurs sont : x = "
            + this.x + " et y = " + this.y
        );
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException();
    }
}