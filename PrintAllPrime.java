import java.util.Scanner;

public class PrintAllPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int low = sc.nextInt();
        int high = sc.nextInt();

        for(int n = low;n <= high; n++){

            boolean isPrime = true;
            for(int div = 2; div*div <= n ; div++){
                if(n % div == 0)
                    isPrime = false;
            }

            System.out.println(isPrime? "Prime Number":"Not Prime Number");
        }

    }
}
