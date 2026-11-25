//TODO: Student POJO with equals/hashCode so HashSet treats equal students as duplicates
// Time: O(1) per equals/hashCode call
// Space: O(1) - two field reads

// Student class for HashSet demonstration - shows proper equals/hashCode implementation

/*
! The POJO for the custom-object collection demos (see Custom.java): a Student with name + rollNo that overrides equals and hashCode so hash-based collections treat two students with the same rollNo as the same student.
*/

/*
! Not a standalone exercise — it's the data half of the equals/hashCode lesson.
*/

//! hashCode built on rollNo only (the prime-multiplier pattern); equals checks reference identity, null, exact class, then the field.
//! Both must be overridden TOGETHER — the contract is: equal objects → equal hashes, or HashSet/HashMap lookups break silently.
//! The toString override is what makes Custom.java's printed set human-readable.

public class Student{
    String name;
    int rollNo;
    public Student(String name, int rollNo){
        this.name = name;
        this.rollNo = rollNo;
    }

    @Override // Custom string representation
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", rollNo=" + rollNo +
                '}';
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + rollNo;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Student other = (Student) obj;
        return rollNo == other.rollNo;
    }

    

}