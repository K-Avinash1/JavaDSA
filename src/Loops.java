// to print the prime numbers in range 100
/*public class Loops {
    public static void main(String[] args) {

        for(int i = 2; i <= 100; i++) {

            boolean isPrime = true;

            for(int j = 2; j < i; j++) {

                if(i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if(isPrime) {
                System.out.print(i + " ");
            }
        }
    }
}*/

public class Loops {
    public static void main(String[] args) {
        for(int i = 50; i <= 100; i++) {
            if(i % 6 == 0) {
                System.out.print(i + " ");
                continue;
            }
        }
    }
}