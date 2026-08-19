package vinay;

interface AA {
    void depo();
}

interface BB {
    void min();
}

public class atm2 implements AA, BB {

    public void depo() {
        System.out.println("dep");
    }

    public void min() {
        System.out.println("min");
    }

    public static void main(String[] args) {
        atm2 v = new atm2();
        v.min();
        v.depo();
    }
}