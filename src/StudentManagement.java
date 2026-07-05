import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement
{
    ArrayList<StudentDetails> al = new ArrayList<>();
    public void addStudent(Scanner sc)
    {
        System.out.println("Enter Student details to add");
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Course: ");
        String course = sc.nextLine();
        System.out.print("Roll: ");
        int roll = sc.nextInt();
        System.out.print("Age: ");
        int age = sc.nextInt();
        System.out.print("Phone: ");
        long phone = sc.nextLong();

        al.add(
                new StudentDetails(name, course, roll, age, phone)
        );
    }
    public void removeStudent(Scanner sc)
    {
        System.out.print("Enter Student id to remove: ");
        int target = sc.nextInt();
        StudentDetails str = al.remove(target - 1);

        if (str != null)
        {
            System.out.println("Successfully removed.");
        } else {
            System.out.println("Can't find student.");
        }
    }
    public void viewStudent(Scanner sc)
    {
        System.out.print("Enter Student id to view: ");
        int target = sc.nextInt();
        for (StudentDetails stud : al) {
            if (al.indexOf(stud) == target - 1) {
                System.out.println("+--------+----------------------+");
                System.out.println("| Name   | " + stud.name + "\n" + "| Course | " + stud.course + "\n" + "| Roll   | " + stud.roll + "\n" + "| Age    | " + stud.age + "\n" + "| Phone  | " + stud.phone);
                System.out.println("+--------+----------------------+");
            }
        }
    }
}
