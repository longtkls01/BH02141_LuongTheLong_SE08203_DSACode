public class Algorithm {

    static int power(int n) {
        if (n == 0) return 1;
        if (n == 1) return 2;

        return 2 * power(n - 1);
    }

    static int factorial(int n) {
        if (n == 0) return 1;

        return n * factorial(n - 1);
    }

    static int sumToN(int n) {
        if (n == 0) return 0;

        return n + sumToN(n - 1);
    }

    static int fib(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;

        return fib(n - 1) + fib(n - 2);
    }


}
