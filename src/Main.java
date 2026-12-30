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
                    int javaMarks = readMark(sc, "Java");

                    System.out.print("Enter DBMS mark: ");
                    int dbmsMarks = readMark(sc, "DBMS");

                    System.out.print("Enter Maths mark: ");
                    int MathsMarks = readMark(sc, "Maths");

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
    static int readMark(Scanner sc, String subject){
        while(true){
            System.out.print("Enter " + subject + " mark: ");
            try{
                int mark = Integer.parseInt(sc.nextLine());
                if (mark >= 0 && mark <= 100) {
                    return mark;
                }System.out.println("Mark must be between 0 and 100");
            }
            catch (NumberFormatException e){
                System.out.println("Please enter a number");
            }
        }
    }
}
