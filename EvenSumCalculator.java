import java.util.*;
public class EvenSumCalculator {
    public static void main (String[]args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        
        long sum = 0;
        for(long i = 0; i <= n; i += 2) {
            sum += i;
        }
        
        System.out.println(sum);
    }
}

