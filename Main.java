import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Create ArrayList and add 10 student objects
        ArrayList<Student> students = new ArrayList<>();
        
        students.add(new Student(105, "Alice Johnson", "123 Main St"));
        students.add(new Student(102, "Bob Smith", "456 Oak Ave"));
        students.add(new Student(108, "Charlie Brown", "789 Pine Rd"));
        students.add(new Student(101, "Diana Prince", "321 Elm St"));
        students.add(new Student(107, "Eve Davis", "654 Maple Dr"));
        students.add(new Student(103, "Frank Miller", "987 Cedar Ln"));
        students.add(new Student(110, "Grace Lee", "147 Birch Ct"));
        students.add(new Student(104, "Henry Wilson", "258 Spruce Way"));
        students.add(new Student(109, "Ivy Chen", "369 Willow Pl"));
        students.add(new Student(106, "Jack Taylor", "741 Ash Blvd"));
        
        // Display original list
        System.out.println("===== Original List =====");
        displayStudents(students);
        
        // Sort by name using NameComparator
        SelectionSort.sort(students, new NameComparator());
        System.out.println("\n===== Sorted by Name =====");
        displayStudents(students);
        
        // Sort by roll number using RollnoComparator
        SelectionSort.sort(students, new RollnoComparator());
        System.out.println("\n===== Sorted by Roll Number =====");
        displayStudents(students);
    }
    
    private static void displayStudents(ArrayList<Student> students) {
        for (Student student : students) {
            System.out.println(student);
        }
    }
}