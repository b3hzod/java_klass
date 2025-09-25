class Student{
    String name;
    String course;
    int age;
    public Student(String name,String course, int age) {
        this.name=name;
        this.course=course;
        this.age=age;

    }
    public void Info(){
    System.out.println("Ismi:"+ name);
    System.out.println("Kurs:"+ course);
    System.out.println("Yoshi:"+ age);
    }
}
public class Main {
    public static void main(String[] args){
Student talaba1=new
        Student("Abrayev Zafar","Qassoblik buyicha",22);
talaba1.Info();
        }
}