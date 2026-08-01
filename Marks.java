import java.util.Scanner;

class Marks {
    double marks1, marks2, marks3;

    Marks(double marks1, double marks2, double marks3) {
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
    }

    void calculate() {
        double total = marks1 + marks2 + marks3;
        double average = total / 3;

        System.out.println("Total Marks = " + total);
        System.out.println("Average Marks = " + average);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks of first subject: ");
        double marks1 = sc.nextDouble();

        System.out.print("Enter marks of second subject: ");
        double marks2 = sc.nextDouble();

        System.out.print("Enter marks of third subject: ");
        double marks3 = sc.nextDouble();

        Marks m1 = new Marks(marks1, marks2, marks3);

        m1.calculate();

        sc.close();
    }
}