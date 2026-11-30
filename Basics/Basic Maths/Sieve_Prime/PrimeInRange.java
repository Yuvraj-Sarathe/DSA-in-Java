import java.util.Scanner;
public class PrimeInRange {
    public static boolean isPrime(int n){
        if(n<2) return false;
        if(n<=3) return true;
        if(n%2==0) return false;
        for(int i=3; i*i<=n; i+=2){
            if(n%i==0) return false;
        }
        return true;
    }
    
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Choose the starting number for range:");
        int start = scanner.nextInt();
        System.out.print("Choose the end number for range:");
        int end = scanner.nextInt();

        for(int i = start; i < end; i++){
            if(isPrime(i)){
                System.out.println(i);
            }
        }

        scanner.close();
    }
}
