//TODO: Demonstrate HashSet with custom Student objects (requires proper equals/hashCode)
// Time: O(1) average per add/contains
// Space: O(n) - HashSet of students

/*
! Reference demo of a HashSet holding CUSTOM objects: four Students are added but only three survive, because Mikky carries a rollNo already used by Yuvraj — and equals/hashCode treat them as the same student.
*/

/*
! Run the file as its own main; the printed set shows the rejected duplicate.
*/

//! HashSet dedup on custom classes only works when equals() and hashCode() are overridden consistently — Student.java implements both on rollNo.
//! Objects with equal hashCodes land in the same bucket; equals() then decides actual duplicate-ness. Skip either override and the set happily keeps both.
//! See Student.java for the POJO and Custom_Collections.java for a second variant of the same contract.

import java.util.HashSet;
import java.util.Set;

// Demonstrates HashSet with custom objects - requires proper equals/hashCode
public class Custom{
    public static void main(String[] args) {
        Set<Student> students = new HashSet<>();
        students.add(new Student("Yuvraj", 1));
        students.add(new Student("Prince", 2));
        students.add(new Student("Hina", 3));
        students.add(new Student("Mikky", 1)); // Duplicate rollNo - won't be added
        System.out.println(students); // Only 3 students, Mikky rejected due to same rollNo
    }
}