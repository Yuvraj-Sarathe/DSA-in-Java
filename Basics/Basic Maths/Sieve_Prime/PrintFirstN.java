public class PrintFirstN {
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
        int count = 0;
        System.out.println(2);
        int n = 3;
        while(count<100){
            if(isPrime(n)){
                System.out.println(n);
                count++;
            }
            n+=2;
        }
    }
}
