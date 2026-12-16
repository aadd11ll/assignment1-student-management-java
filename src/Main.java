public class Main {
    public static Student getTopStudent(Student[] arr) {
        if (arr == null) throw new IllegalArgumentException("Student array cannot be null");
        Student top = null;
        for (Student student : arr) {
            if (student != null && (top == null || student.getGpa() > top.getGpa())) top = student;
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) throw new IllegalArgumentException("Student array cannot be null");
        int count = 0;
        for (Student student : arr) if (student != null && student.isHonors()) count++;
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) throw new IllegalArgumentException("Student array cannot be null");
        int total = 0;
        for (Student student : arr) if (student != null) total = Math.addExact(total, student.getCredits());
        return total;
    }

    public static void main(String[] args) {
        Student[] students = {
            new Student("Seryktay Adil", "S001", "Computer Science"),
            new Student("Lapshin Kirill", "S002", "Mathematics"),
            new Student("Mazhitov Aslan", "S003", "Information Systems"),
            new Student("Suleimenov Alfarabi", "S004", "Computer Science"),
            new Student("Temirsaid Bekhan", "S005", "Data Science")
        };
        double[] gpas = {3.80, 3.20, 3.65, 2.90, 3.95};
        int[] credits = {42, 36, 49, 31, 45};
        Course course = new Course("Introduction to Programming", "Course Instructor", students.length);

        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(gpas[i]);
            students[i].addCredits(credits[i]);
            course.addStudent(students[i], i);
            System.out.println(students[i]);
        }
        System.out.println("\n" + course);
        System.out.println("Highest-credit student: " + course.highestCreditStudent());
        System.out.println("Highest GPA student: " + getTopStudent(students));
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }
}
