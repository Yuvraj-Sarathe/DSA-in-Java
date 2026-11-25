//TODO: Check if a number is prime by trial division up to sqrt(n)
// Time: O(sqrt(n)) - odd divisors only
// Space: O(1) - no extra structures
// SOLVE: boolean isPrime(int n)

/*
! Given an integer n, return true if n is prime, false otherwise — trial division up to √n, checking only odd divisors.
*/

/*
! Example: 2 → true; 15 → false (3 × 5); 97 → true.
*/

public class Prime {
    public boolean isPrime(int n) {
        //! basic approach but I used Sieve of Eratosthenes for other problems to reduce time complexity
        //! This solution is only applied here and not anywhere else
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for(int i=3; i<=Math.sqrt(n); i+=2){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
}

// TEST: n=2 -> true
// TEST: n=15 -> false
// TEST: n=97 -> true
