public final class Singleton {

    private static Singleton instance = null;

    private String attribute1;
    private int attribute2;

    // Private constructor
    private Singleton() {
        super();
    }

    // Returns the single instance
    public static Singleton getInstance() {

        if (instance == null) {
            instance = new Singleton();
        }

        return instance;
    }

    public void op1(int x, int y, int z) {

        this.attribute1 = "bonjour";

        System.out.println("Operation 1");
        System.out.println("Attribute 1 = " + attribute1);
    }

    public void op2(int x, int y, int z) {

        this.attribute2 = x + y + z;

        System.out.println("Operation 2");
        System.out.println("Attribute 2 = " + attribute2);
    }

    // Main method
    public static void main(String[] args) {

        Singleton singl = Singleton.getInstance();

        singl.op1(1, 2, 3);
        singl.op2(3, 4, 5);

        Singleton singl2 = Singleton.getInstance();

        System.out.println(
            "Same instance? " + (singl == singl2)
        );
    }
}