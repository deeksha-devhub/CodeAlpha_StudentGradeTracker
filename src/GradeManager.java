import java.util.ArrayList;
public class GradeManager {
    private final ArrayList<Student> students = new ArrayList<>();
    public void addStudent(Student student){
        students.add(student);
    }
    public void viewAll(){
        if(students.isEmpty()){
            System.out.println("No students found");
            return;
        }
        for(Student s: students){
            System.out.println("Roll Number: "+s.getRollNumber()+"\nName: "+s.getName()+"\nTotal marks: "+s.getTotal()+"\nAverage marks: "+String.format("%.2f", s.getAverage())+"\nGrade: "+s.getGrade());
            System.out.println("=============================");
        }
    }

    public boolean  isRollNumberTaken(String rollNumber){
        return findByRollNumber(rollNumber) != null;
    }

    public void showSummary(){
        if(students.isEmpty()){
            System.out.println("No students found");
            return;
        }
        Student topper = students.getFirst();
        Student lowest = students.getFirst();
        double sum = 0;

        for(Student s: students){
            sum += s.getAverage();
            if(s.getAverage() > topper.getAverage()){
                topper = s;
            }
            if(s.getAverage() < lowest.getAverage()){
                lowest = s;
            }
        }

        System.out.println("Class Average: "+String.format("%.2f",sum/students.size()));
        System.out.println("Topper: " + topper.getName() + " (" + String.format("%.2f", topper.getAverage()) + ")");
        System.out.println("Lowest: " + lowest.getName() + " (" + String.format("%.2f", lowest.getAverage()) + ")");
    }
    public Student findByRollNumber(String rollNumber){
        for(Student s: students){
            if(s.getRollNumber().equalsIgnoreCase(rollNumber)){
                return s;
            }
        }
        return null;
    }

    public void searchStudent(String rollNumber){
        Student student = findByRollNumber(rollNumber);

        if (student == null) {
            System.out.println("Student not found");
            return;
        }
        System.out.println("Name: " + student.getName());
        System.out.println("Total marks: " + student.getTotal());
        System.out.println("Average marks: " + String.format("%.2f", student.getAverage()));
        System.out.println("Grade: " + student.getGrade());
    }
    public void deleteStudent(String rollNumber) {
        Student student = findByRollNumber(rollNumber);

        if (student == null) {
            System.out.println("Student not found");
            return;
        }

        students.remove(student);
        System.out.println("Student deleted");
    }
}
