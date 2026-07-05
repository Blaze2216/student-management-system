import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagement obj = new StudentManagement();
        System.out.println("==========Welcome to Student Management System==========");
        boolean isTrue = true;
        int ch;

        while (isTrue) {
            System.out.println("1: Enroll a student.");
            System.out.println("2: Remove a student.");
            System.out.println("3: View a student.");
            System.out.println("4: Search a student");
            System.out.println("5: Edit student information.");
            System.out.println("0: Exit");

            ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> {
                    obj.addStudent(sc);
                }
                case 2 -> {
                    obj.removeStudent(sc);
                }
                case 3 -> {
                    obj.viewStudent(sc);
                }
                case 4 -> {
                    System.out.println("Feature is being planned.");
                }
                case 5 -> {
                    System.out.println("Feature coming soon!");
                }
                case 0 -> isTrue = false;
                default -> System.out.println("Enter a valid option.");
            }
        }
    }
}