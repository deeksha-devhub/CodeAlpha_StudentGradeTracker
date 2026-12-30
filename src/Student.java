public class Student {
    private final String rollNumber;
    private String name;
    private String email;
    private String address;
    private String phoneNumber;
    private int javaMarks;
    private int dbmsMarks;
    private int mathsMarks;

    //constructors
    public Student(String rollNumber, String name, String email, String address,
                   String phoneNumber, int javaMarks, int dbmsMarks, int mathsMarks){
        this.rollNumber = rollNumber;
        this.name = name;
        this.email = email;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.javaMarks = javaMarks;
        this.dbmsMarks = dbmsMarks;
        this.mathsMarks = mathsMarks;
    }

    //getters methods
    public String getRollNumber(){
        return rollNumber;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getAddress() {
        return address;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public int getJavaMarks() {
        return javaMarks;
    }
    public int getDbmsMarks() {
        return dbmsMarks;
    }
    public int getMathsMarks() {
        return mathsMarks ;
    }

    //setter methods
    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public void setJavaMarks(int javaMarks) {
        this.javaMarks = javaMarks;
    }
    public void setDbmsMarks(int dbmsMarks) {
        this.dbmsMarks = dbmsMarks;
    }
    public void setMathsMarks(int mathsMarks) {
        this.mathsMarks = mathsMarks;
    }

    public int getTotal(){
        return (javaMarks + dbmsMarks + mathsMarks) ;
    }
    public double getAverage(){
        return getTotal()/3.0;
    }
    public String getGrade(){
        if(getAverage() >= 90){
            return "Grade A";
        } else if (getAverage() >= 70){
            return "Grade B";
        }else if(getAverage() >= 40){
           return "Grade C";
        }else{
            return "Grade F";
        }
    }
}
