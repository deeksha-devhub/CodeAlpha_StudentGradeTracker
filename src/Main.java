import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        GradeManager manager = new GradeManager();

        while(true){
            System.out.println("===== Student Grade Tracker =====");
            System.out.println("1. Add student");
            System.out.println("2. View all students");
            System.out.println("3. Summary report");
            System.out.println("4. Search");
            System.out.println("5. Delete student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();
            switch(choice){
                case "1":
                    String rollNumber = readRollNumber(sc, manager);

                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter address: ");
                    String address = sc.nextLine();

                    System.out.print("Enter phoneNumber: ");
                    String phonenumber = sc.nextLine();


                    int javaMarks = readMark(sc, "Java");
                    int dbmsMarks = readMark(sc, "DBMS");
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
                    manager.showSummary();
                    break;
                case "4":
                    System.out.print("Enter roll number to search: ");
                    manager.searchStudent(sc.nextLine());
                    break;
                case "5":
                    System.out.print("Enter roll number to delete: ");
                    manager.deleteStudent(sc.nextLine());
                    break;
                case "6":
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

    static String readRollNumber(Scanner sc, GradeManager manager){
        while(true){
            System.out.print("Enter the roll number: ");
            String rollNumber = sc.nextLine();

            if(rollNumber.isBlank()){
                System.out.println("Roll number cannot be empty");
            }else if(manager.isRollNumberTaken(rollNumber)){
                System.out.println("Roll number already exists");
            }else{
                return rollNumber;
            }
        }
    }
}
