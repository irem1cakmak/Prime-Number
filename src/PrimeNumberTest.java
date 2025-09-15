import java.util.Scanner;

public class PrimeNumberTest {
    public static void main(String[] args) {
        PrimeNumber p_number= new PrimeNumber();
        p_number.prime(9);

        System.out.println("--------------");

        Scanner input= new Scanner(System.in);
        System.out.print("Listeleceğiniz asal sayı giriniz : ");
        int number= input.nextInt();

         PrimeNumberList list=new PrimeNumberList();
         list.primelist(number);


    }
}
