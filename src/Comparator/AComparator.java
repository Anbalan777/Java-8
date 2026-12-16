package Comparator;



import java.util.*;

 class Student1 {

    String name;
    int age;
    String dept;

    public Student1(String name, int age, String dept) {
        this.name = name;
        this.age = age;
        this.dept = dept;
    }

    public static void main(String[] args) {

        List<Student1> list = new ArrayList<>();

        list.add(new Student1("Ram", 18, "AIDS"));
        list.add(new Student1("Karan", 20, "IT"));
        list.add(new Student1("Sam", 32, "CSE"));
        list.add(new Student1("Siva", 21, "ECE"));
        list.add(new Student1("Athish", 15, "CSE"));

        // Comparator.comparing()
        Comparator<Student1> comp =
                Comparator.comparing(s -> s.age);

        // Sorting
        list.sort(comp);

        // Printing
        for (Student1 s : list) {
            System.out.println(
                s.name + " " + s.age + " " + s.dept
            );
        }
    }
}
