package vinay;

public class poly2 {

    void minbal() {
        System.out.println("First method");
    }

    void minbal(int a) {
        System.out.println("Second method: " + a);
    }

    public static void main(String[] args) {
        poly2 test = new poly2();

        test.minbal();
        test.minbal(3);
    }
}