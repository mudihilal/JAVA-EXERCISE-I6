public class Exercise4_Course {

    private String courseCode, courseName, instructorName;
    private int creditHours, maxCapacity, enrolledStudents;
    private boolean isActive;

    public Exercise4_Course() {}

    public Exercise4_Course(String code,String name,int credits,int max){
        courseCode=code; courseName=name;
        setCreditHours(credits);
        setMaxCapacity(max);
        enrolledStudents=0;
        isActive=true;
    }

    public void setCreditHours(int ch){
        if(ch>=1 && ch<=6) creditHours=ch;
    }

    public void setMaxCapacity(int max){
        if(max>0) maxCapacity=max;
    }

    public void assignInstructor(String name){
        instructorName=name;
    }

    public boolean enrollStudent(){
        if(enrolledStudents<maxCapacity){
            enrolledStudents++;
            return true;
        }
        return false;
    }

    public void dropStudent(){
        if(enrolledStudents>0) enrolledStudents--;
    }

    public int getAvailableSeats(){
        return maxCapacity-enrolledStudents;
    }

    public boolean isFull(){
        return enrolledStudents==maxCapacity;
    }

    public void cancelCourse(){
        if(enrolledStudents==0) isActive=false;
    }

    public void displayCourseInfo(){
        System.out.println(courseName+" | Enrolled: "+enrolledStudents+
                " | Seats left: "+getAvailableSeats());
    }

    public static void main(String[] args){
        Exercise4_Course c1=new Exercise4_Course("PT821","OOP",3,40);
        Exercise4_Course c2=new Exercise4_Course("PT822","DB Systems",3,35);

        c1.assignInstructor("Dr. Ali");
        c2.assignInstructor("Dr. Sara");

        for(int i=0;i<38;i++) c1.enrollStudent();

        c1.displayCourseInfo();
        System.out.println("Full? "+c1.isFull());

        for(int i=0;i<5;i++) c1.enrollStudent();

        for(int i=0;i<3;i++) c1.dropStudent();

        c1.displayCourseInfo();
        c2.displayCourseInfo();
    }
}