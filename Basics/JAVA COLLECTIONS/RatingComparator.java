//TODO: Comparator that orders MovieComparable objects by rating (custom external sorting logic)
// Time: O(1) per compare (field comparison)
// Space: O(1) - no extra structures

/*
! The external sorting strategy for the movie demos: a Comparator<MovieComparable> ordering by rating in DESCENDING order (higher ratings first), so the Movie class can keep its single natural order.
*/

/*
! Not a standalone exercise — consumed by ComparableVsComparatorDemo.java via `Collections.sort(movies, new RatingComparator())`.
*/

//! Comparator = a pluggable, per-use-case order kept OUTSIDE the data class — you can define as many as you like for one type.
//! `Double.compare(m2.getRating(), m1.getRating())` — swapping the arguments flips to descending without negation tricks.
//! Pairs with the lambda and Comparator.comparing variants shown in the demo file.

import java.util.Comparator;

// This is a separate class that implements Comparator.
// It defines a custom sorting logic for MovieComparable objects based on rating.
public class RatingComparator implements Comparator<MovieComparable> {

    @Override
    public int compare(MovieComparable m1, MovieComparable m2) {
        // Sorts movies by rating in descending order (higher ratings first).
        return Double.compare(m2.getRating(), m1.getRating());
    }
}