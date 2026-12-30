import java.util.ArrayList;
public class GradeManager {
    private ArrayList<Student> students = new ArrayList<>();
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
        for(Student s: students){
            if(s.getRollNumber().equalsIgnoreCase(rollNumber)){
                return true;
            }
        }
        return false;
    }
}
