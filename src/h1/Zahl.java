package h1;

public class Zahl {

    public boolean even = false;
    public boolean small = false;
    public boolean positive = false;

    public int num = 42;

    public void setEven() {
        if (num % 2 == 0) {
            even = true;
        } else {
            even = false;
        }
        System.out.println("even = " + even);
    }

    public void setPositive() {
        if (num > 0) {
            positive = true;
        } else {
            positive = false;
        }
        System.out.println("positive = " + positive);
    }

    public void setSmall() {
        if (num < 100) {
            small = true;
        } else {
            small = false;
        }
        System.out.println("small = " + small);
    }
}

