//TODO: Demonstrate sorting a list of movies with Comparable (natural order) vs Comparator (custom order)
// Time: O(n log n) - Collections.sort per ordering
// Space: O(n) - list + boxed elements

/*
! Reference demo of Java's two sorting mechanisms, using a list of movies: Comparable (the class's built-in "natural order") versus Comparator (an external, pluggable order).
*/

/*
! The main sorts the same movie list four ways — natural order by year, by rating with a Comparator class, by title with a lambda Comparator, and by title with Comparator.comparing — printing the list after each sort.
*/

/*
! Run the file as its own main; no harness cases (it's a demonstration).
*/

//! `Collections.sort(movies)` alone uses MovieComparable.compareTo — natural order = release year.
//! `Collections.sort(movies, new RatingComparator())` overlays an external strategy: rating, descending.
//! The lambda `(m1, m2) -> m1.getTitle().compareTo(m2.getTitle())` and the `Comparator.comparing(MovieComparable::getTitle)` method reference are the modern one-liners for ad-hoc orders.
//! Pairs with MovieComparable.java and RatingComparator.java in this folder.

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparableVsComparatorDemo {
    public static void main(String[] args) {
        List<MovieComparable> movies = new ArrayList<>();
        movies.add(new MovieComparable("The Dark Knight", 2008, 9.0));
        movies.add(new MovieComparable("Inception", 2010, 8.8));
        movies.add(new MovieComparable("Parasite", 2019, 8.6));
        movies.add(new MovieComparable("The Godfather", 1972, 9.2));

        System.out.println("Original list of movies:");
        movies.forEach(System.out::println);

        // 1. Sorting using the "natural order" defined by Comparable (by year)
        System.out.println("\nSorting by natural order (year) using Comparable...");
        Collections.sort(movies);
        movies.forEach(System.out::println);

        // 2. Sorting using a custom Comparator (by rating)
        System.out.println("\nSorting by rating using RatingComparator...");
        Collections.sort(movies, new RatingComparator());
        movies.forEach(System.out::println);

        // 3. Sorting using another custom Comparator (by title) defined with a lambda
        // This shows the modern, concise way to create a Comparator on the fly.
        System.out.println("\nSorting by title using a lambda-based Comparator...");
        Comparator<MovieComparable> titleComparator = (m1, m2) -> m1.getTitle().compareTo(m2.getTitle());
        Collections.sort(movies, titleComparator);
        movies.forEach(System.out::println);

        // Even more concise way using Comparator.comparing helper method
        System.out.println("\nSorting by title using Comparator.comparing...");
        movies.sort(Comparator.comparing(MovieComparable::getTitle));
        movies.forEach(System.out::println);
    }
}