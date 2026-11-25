//TODO: Find HCF/GCD of two numbers with the recursive Euclidean algorithm
// Time: O(log min(a,b)) - remainder shrinks the problem fast
// Space: O(log min(a,b)) - recursion depth
// SOLVE: int findHcf(int a, int b)

/*
 * Euclidean Algorithm: HCF(a,b) = HCF(b, a%b)
 * Example: HCF(48, 18)
 * → HCF(18, 12)  [48%18=12]
 * → HCF(12, 6)   [18%12=6]
 * → HCF(6, 0)    [12%6=0]
 * → Result: 6 ✅
 */

/*
! Find the HCF (GCD) of two numbers using the recursive Euclidean algorithm: HCF(a, b) = HCF(b, a mod b).
*/

/*
! Example: HCF(48, 18): 48 % 18 = 12 → HCF(18, 12); 18 % 12 = 6 → HCF(12, 6); 12 % 6 = 0 → HCF(6, 0) = 6. HCF(x, 0) = x.
*/

//! Base cases: b == 0 returns a (and a == 0 returns b) — dividing by zero remainder terminates the chain.
//! Recursive step: findHcf(b, a % b) — the remainder strictly shrinks min(a, b), giving O(log min(a, b)) depth.
//! Why it works: any common divisor of a and b also divides a % b, so the GCD is preserved by the reduction.

public class HCF {
    public int findHcf(int a, int b){
        // Base cases: when one number is zero
        if(b == 0){
            return a;
        }
        if(a == 0){
            return b;
        }
        // Euclidean algorithm: recursively reduce
        return findHcf(b, a % b);
    }
}

// TEST: a=48, b=18 -> 6
// TEST: a=0, b=7 -> 7
// TEST: a=17, b=5 -> 1
