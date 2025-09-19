package Basics;

public class DigitProduct {
    public static void main(String[] args) {
        System.out.println(digitprod(120));

    }
    static int digitprod(int n) {
        if (n%10 == n) {
            return n;
        }
        return (n%10) * digitprod(n/10);
    }
}
