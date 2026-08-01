import java.util.Scanner;

class Employee {
    String name;
    int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter first employee name: ");
        String name1 = sc.nextLine();

        System.out.print("Enter first employee ID: ");
        int id1 = sc.nextInt();
        sc.nextLine();

        
        System.out.print("Enter second employee name: ");
        String name2 = sc.nextLine();

        System.out.print("Enter second employee ID: ");
        int id2 = sc.nextInt();

    
        Employee e1 = new Employee(name1, id1);
        Employee e2 = new Employee(name2, id2);

        System.out.println("\nFirst Employee Details:");
        e1.display();

        System.out.println("\nSecond Employee Details:");
        e2.display();

        sc.close();
    }
}