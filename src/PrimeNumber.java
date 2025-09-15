public class PrimeNumber {

    static void prime(int i){
        boolean isPrime = true;
        for (int j = 2; j <= Math.sqrt(i); j++) {
            if (i % j == 0) {
                isPrime = false;
                break;
            }
        }
        if (isPrime) {
            System.out.println(i + " Asal sayıdır.");
        } else {
            System.out.println(i + " Asal sayı değildir.");
        }

    }

}
