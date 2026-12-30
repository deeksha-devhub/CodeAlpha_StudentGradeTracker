import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        GradeManager manager = new GradeManager();

        while(true){
            System.out.println("===== Student Grade Tracker =====");
            System.out.println("1. Add student");
            System.out.println("2. View all students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();
            switch(choice){
                case "1":
                    System.out.print("Enter RollNumber: ");
                    String rollNumber = sc.nextLine();

                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter address: ");
                    String address = sc.nextLine();

                    System.out.print("Enter phoneNumber: ");
                    String phonenumber = sc.nextLine();

                    System.out.print("Enter Java mark: ");
                    int javaMarks = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter DBMS mark: ");
                    int dbmsMarks = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Maths mark: ");
                    int MathsMarks = Integer.parseInt(sc.nextLine());

                    Student student = new Student(rollNumber, name, email, address,
                            phonenumber, javaMarks, dbmsMarks, MathsMarks);
                    manager.addStudent(student);
                    System.out.println("Student added");

                    break;
                case "2":
                    manager.viewAll();
                    break;
                case "3":
                    return;
                default:
                    System.out.print("Invalid choice");
            }
        }

    }
}
