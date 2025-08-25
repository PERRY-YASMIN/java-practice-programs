
import java.util.Scanner;

class Student {
    String name; int rollNo; double cgpa;

    Student() { this("Unknown",0,0.0); } // default
    Student(String n, int r, double c) { name=n; rollNo=r; cgpa=c; }

    void display() {
        System.out.println(name + " | RollNo: " + rollNo + " | CGPA: " + cgpa);
    }
}

class Department {
    String deptName, hodName;
    Student[] students; int count=0;

    Department(String d, String h, int size) {
        deptName=d; hodName=h; students=new Student[size];
    }

    void addStudent(String n,int r,double c) {
        if(count<students.length) students[count++]=new Student(n,r,c);
    }

    void displayStudents() {
        System.out.println("\nDept: " + deptName + " | HOD: " + hodName);
        for(int i=0;i<count;i++) students[i].display();
    }
}

public class exp_4_3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.println("URK24CS1044 - SHAIK YASMIN");
        // Create 1 dept (smaller demo)
        System.out.print("Enter Dept Name & HOD: ");
        String dept=sc.nextLine(), hod=sc.nextLine();
        System.out.print("Enter no. of students: ");
        int n=sc.nextInt(); sc.nextLine();

        Department d=new Department(dept,hod,n);

        // Input students
        for(int i=0;i<n;i++){
            System.out.println("Enter name, rollNo, cgpa:");
            d.addStudent(sc.nextLine(),sc.nextInt(),sc.nextDouble());
            sc.nextLine();
        }

        // Display all students
        d.displayStudents();
        sc.close();
    }
}

