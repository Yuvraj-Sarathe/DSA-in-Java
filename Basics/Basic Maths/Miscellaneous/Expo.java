//TODO: Raise x to the power n (Math.pow active; iterative binary exponentiation kept commented) - LeetCode 50
// Time: O(1) with Math.pow (binary exponentiation alternative: O(log n))
// Space: O(1) with Math.pow (binary exponentiation alternative: O(1))
// SOLVE: double myPow(double x, int n)

/*
! Compute x raised to the power n (x^n), where n can be negative. This file ships the one-line Math.pow(x, n) answer, with the hand-rolled iterative binary exponentiation kept commented right below it.
*/

/*
! Example: 2.0^10 → 1024.0; 2.0^-2 → 0.25; anything^0 → 1.0.
*/

class Expo {
    public double myPow(double x, int n) {
        //! The following is the most basic solution which everyone will get inn their first try
        
        return Math.pow(x,n);

        //! The following is the core concept of the solution
        //~ remove comments to use it

        /* 
        double ans=1;
        int m=n;
        if(n<0){
            n=-n;
        }
        while(n>0){
            if(n%2==1){
                ans=ans*x;
                n=n-1;
            }
            else{
                n=n/2;
                x=x*x;
            }
        }
        if(m<0){
            ans=1/ans;
        }
        return ans; 
        */

    }
}

// TEST: x=2.0, n=10 -> 1024
// TEST: x=2.0, n=-2 -> 0.25
// TEST: x=1.0, n=0 -> 1
