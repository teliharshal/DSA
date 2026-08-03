import java.util.Scanner;
//fibonacci Series : 0 1 1 2 3 5 8 13
public class FibonacciSeries {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int first = 0;
        int second = 1;
        System.out.println("Fibonaaci Series is \n" + first);
        for(int i = 2; i<=n ;i++){
           int third = first + second;
           second = first;
           first = third;
           System.out.println(third);
        }
    }
}
