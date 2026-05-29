import java.util.ArrayList;
import java.util.Scanner;

public class Main {

  static   ArrayList<Student> students = new ArrayList<Student>();
  static   Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
       menu();
    }

    private static void menu(){

        System.out.println(" ");
        System.out.println("--------Choices--------");
        System.out.println("1. Add student");
        System.out.println("2. View students");
        System.out.println("3. Exist");
        System.out.println("------------------------");
        System.out.print("Enter your choice : ");
        int choice = scan.nextInt();

        switch (choice){
            case (1):
                addStudent();
                menu();
                break;

            case (2):
                viewStudents();
                menu();
                break;
            default:
                System.out.println("Thank you");
                break;
        }

    }

    public static void addStudent() {
        System.out.println(" ");
        System.out.print("Enter Student Name : " );
        String a = scan.next();
        System.out.print("Enter Student Mark : " );
        int b = scan.nextInt();

        Student std  = new Student();

        std.name = a;
        std.sub1 = b;

        students.add(std);
    }

    public static void viewStudents() {
        System.out.println(" ");
        for (Student s : students) {
            System.out.println("Name : " + s.name +"  "+"Mark : " + s.sub1);

        }
        lowestMArk();
        highMArk();
        avgMark();

    }

    public static void lowestMArk(){
        int min = students.get(0).sub1;

        for(int i = 0 ; i < students.size() ; i++){
            if(min > students.get(i).sub1){
                min = students.get(i).sub1;
            }
        }

        for(int i = 0 ; i < students.size() ; i++){
            if(min == students.get(i).sub1){
                System.out.println(" ");
                System.out.println("-----------------Lowest Mark-----------------");
                System.out.println("Name : " +students.get(i).name +"  "+"Mark : " +students.get(i).sub1);
            }
        }
    }

    public static void highMArk(){
        int max = students.get(0).sub1;

        for(int i = 0 ; i < students.size() ; i++){
            if(max < students.get(i).sub1){
                max = students.get(i).sub1;
            }
        }

        for(int i = 0 ; i < students.size() ; i++){
            if(max == students.get(i).sub1){
                System.out.println(" ");
                System.out.println("-----------------Highest Mark-----------------");
                System.out.println("Name : " +students.get(i).name +"  " + "Mark : " + students.get(i).sub1);
            }
        }
    }

    public static void avgMark(){

        int total =0;
        for (int i =0;i< students.size();i++){
            total +=students.get(i).sub1;
        }

        float avg = total/students.size();
        System.out.println(" ");
        System.out.println("--------Average Mark--------");
        System.out.println("Average : "+avg);
        System.out.println("----------------------------");




    }
}