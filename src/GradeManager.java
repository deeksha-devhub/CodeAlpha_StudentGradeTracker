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
            System.out.println("Roll Number: "+s.getRollNumber()+" Name: "+s.getName()+" Total marks: "+s.getTotal()+" Average marks: "+String.format("%.2f", s.getAverage())+" Grade: "+s.getGrade());
        }
    }
}
