public class PrimeNumberList {
    static void primelist(int number) {
        int count = 0;
        for (int i = 2; i <= number; i++) {
            if (isPrime(i)) {
                System.out.println(i);
                count++;
            }
        }
        System.out.println("Toplam asal sayı sayısı: " + count);
    }

    // Asal sayı kontrolü
    static boolean isPrime(int n) {
        
        for (int j = 2; j * j <= n; j++) {
            if (n % j == 0) return false;
        }
        return true;
    }

}
