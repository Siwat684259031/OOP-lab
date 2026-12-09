public class Grade {
    public static void main(String[] args) {

    String name = "Siwat";
    int mid = 26;
    int finals = 30;
    int accPoints = 15;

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
        System.out.println("คะแนนกลางภาคได้ | "+mid);
        System.out.println("คะแนนปลายภาคได้ | "+finals);
        System.out.println("คะแนนเก็บได้ | "+accPoints);

     }
}