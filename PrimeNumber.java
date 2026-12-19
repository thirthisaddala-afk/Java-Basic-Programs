// Program: Check Prime Number

class PrimeNumber {
    public static void main(String[] args) {

        int number = 7;
        boolean prime = true;

        if (number <= 1) {
            prime = false;
        }

        for (int i = 2; i <= number / 2; i++) {
            if (number % i == 0) {
                prime = false;
                break;
            }
        }

        if (prime) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not a Prime Number");
        }
    }
}
