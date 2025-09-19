package Basics;

public class PrintNumberRecursion {
    public static void main(String[] args) {

        printNum(1);
    }
    static void printNum(int n) {
        // Base condition
        if (n == 5) {
            System.out.println(5);
            return;
        }
        System.out.println(n);
        // recursive call
        // if you are calling a function again and again, you can treat it as a separate call in the stack.
        printNum(n + 1);
    }
}
