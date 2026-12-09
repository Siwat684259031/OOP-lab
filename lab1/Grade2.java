import java.util.Scanner;

public class Grade2 {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);

    System.out.print("Enter Name : ");
    String name = sc.nextLine();
    

    System.out.print("Enter score midterm : ");
    int mid = sc.nextInt();

    System.out.print("Enter score final : ");
    int finals = sc.nextInt();
    
    System.out.print("Enter score accPoints : ");
    int accPoints = sc.nextInt();

    int totalScore = mid + finals + accPoints;

    if(totalScore>=80){
        System.out.println("--------"+name+" ได้เกรด A-----------");
    }else if(totalScore>=70){
        System.out.println("--------"+name+" ได้เกรด B-----------");
    }else if(totalScore>=60){
        System.out.println("---------"+name+" ได้เกรด C-----------");
    }else if(totalScore>=50){
        System.out.println("---------"+name+" ได้เกรด D-----------");
    }else {
        System.out.println("---------"+name+" ได้เกรด F-----------");

    }

    System.out.println(name);
    System.out.println("คะแนนกลางภาคได้ | "+mid);
    System.out.println("คะแนนปลายภาคได้ | "+finals);
    System.out.println("คะแนนเก็บได้ | "+accPoints);

     }
}