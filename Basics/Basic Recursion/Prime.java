//TODO: Check primality with recursion instead of a loop (iterative version lives in ../Basic Maths/Sieve_Prime/Prime.java)
// Time: O(sqrt(n)) - recursive odd-divisor checks
// Space: O(sqrt(n)) - recursion stack
// SOLVE: boolean checkPrime(int num)

/*
! Check whether a number is prime using recursion instead of a loop (the iterative trial-division version lives in Basics/Basic Maths/Sieve_Prime/Prime.java).
*/

/*
! A prime has no divisors other than 1 and itself. Return true/false accordingly.
*/

//! Handle small cases first: n <= 1 not prime, 2 prime, even numbers not prime.
//! primeHelp then walks odd divisors 3, 5, 7... recursively, stopping as soon as div*div > n (nothing beyond sqrt can be a new factor).
//! O(sqrt(n)) comparisons, O(sqrt(n)) stack.

public class Prime { 
    public boolean checkPrime(int num) { 
        if (num <= 1) return false; 
        if (num == 2) return true; 
        if (num % 2 == 0) return false; 
        
        return primeHelp(num, 3);
    } 

    private boolean primeHelp(int n, int div) { 
        if (div * div > n) return true; 
        if (n % div == 0) return false; 
        
        return primeHelp(n, div + 2);
    }
}

// TEST: num=2 -> true
// TEST: num=15 -> false
// TEST: num=97 -> true
