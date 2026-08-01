import java.util.Scanner;

class Student1 {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter first student name: ");
        String name1 = sc.nextLine();

        System.out.print("Enter first student age: ");
        int age1 = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter second student name: ");
        String name2 = sc.nextLine();

        System.out.print("Enter second student age: ");
        int age2 = sc.nextInt();

      
        Student s1 = new Student(name1, age1);
        Student s2 = new Student(name2, age2);

        System.out.println("\nFirst Student Details:");
        s1.display();

        System.out.println("\nSecond Student Details:");
        s2.display();

        sc.close();
    }
}