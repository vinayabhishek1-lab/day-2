package vinay;

public class constructoroverload {

    public constructoroverload() {
        System.out.println("Hello world");
    }

    public constructoroverload(int a) {
        System.out.println("Hello world contr");
    }

    public static void main(String[] args) {
        new constructoroverload();
        new constructoroverload(3);
    }
}