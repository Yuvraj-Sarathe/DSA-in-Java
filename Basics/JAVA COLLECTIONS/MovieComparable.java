//TODO: Movie class implementing Comparable so movies sort naturally by release year
// Time: O(1) per compareTo (field comparison)
// Space: O(1) - no extra structures

// This class implements Comparable to define its "natural" sorting order.
// The natural order here is based on the release year.

/*
! The data class for the sorting demos: a Movie (title, year, rating) implementing Comparable<MovieComparable> so its NATURAL order is by release year.
*/

/*
! Not a standalone exercise — it's consumed by ComparableVsComparatorDemo.java. compareTo returns `Integer.compare(this.year, other.year)`.
*/

//! Comparable = the class's own default order, baked in once, used automatically by any no-Comparator sort call.
//! Integer.compare returns negative/zero/positive — the sign IS the ordering. Never use `a - b` on ints (overflow risk) or doubles (wrong for values near zero).
//! Kept immutable (final fields) so it stays safe to sort and share.

public class MovieComparable implements Comparable<MovieComparable> {
    private final String title;
    private final int year;
    private final double rating;

    public MovieComparable(String title, int year, double rating) {
        this.title = title;
        this.year = year;
        this.rating = rating;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public double getRating() {
        return rating;
    }

    @Override
    public String toString() {
        return "Movie{" + "title='" + title + '\'' + ", year=" + year + ", rating=" + rating + '}';
    }

    // This is the single method from the Comparable interface.
    // It defines the natural sorting order for MovieComparable objects.
    @Override
    public int compareTo(MovieComparable other) {
        // Sorts movies by their release year (ascending).
        return Integer.compare(this.year, other.year);
    }
}