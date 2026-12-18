class Student{
    int id;
    String name;
    float cgpa;
    char grade;
    String dept;
    boolean isAttendingClass(boolean ans)
    {
        return ans;
    }
    void displayDetails()
    {
        System.out.println("ID :"+id);
        System.out.println("Name :"+name);
        System.out.println("CGPA :"+cgpa);
        System.out.println("Grade :"+grade);
        System.out.println("Department :"+dept);
    }
}
class ClassNObject {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.id = 1;
        s1.name = "Raj";
        s1.cgpa = 6.7f;
        s1.grade = "D";
        s1.dept = "cse";

        System.out.println("Attending Class : "+s1.isAttendingClass);
        s1.displayDetails();
    }
}