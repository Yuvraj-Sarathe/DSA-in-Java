//TODO: POJO with equals/hashCode contract used to compare custom collection elements
// Time: O(1) per equals/hashCode call
// Space: O(1) - two field reads

/*
! A small POJO (name + rollNo) demonstrating the equals/hashCode contract that hash-based collections rely on — it's the data class L09Collections uses to show custom sorting.
*/

/*
! Not a runnable exercise: it exists as a reusable data-only class (it deliberately no longer implements Comparable).
*/

//! hashCode() via `Objects.hash(rollNo)`; equals() compares rollNo behind the standard this == obj / null / getClass() guards.
//! toString() renders as name(rollNo) so printed collections stay readable.
//! The contract: equal objects MUST have equal hashes — override the pair together or HashSet/HashMap silently misbehave.

import java.util.Objects;

// A simple POJO (Plain Old Java Object) to represent a student.
// It no longer implements Comparable, making it a more reusable data-only class.
public class Custom_Collections {
    String name;
    int rollNo;
    public Custom_Collections(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(rollNo);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Custom_Collections other = (Custom_Collections) obj;
        return rollNo == other.rollNo;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    // Provides a clear string representation of the object.
    @Override
    public String toString() {
        return name + "(" + rollNo + ")";
    }
}
