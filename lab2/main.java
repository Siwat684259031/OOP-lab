
public class main {
        public static void main(String[] args) {

                Student Studen1 = new Student();
                Studen1.name = "Alice";
                Studen1.score = 85;

                System.out.println(
                                "ชื่อ :" + Studen1.name + " | " + "ได้คะแนน :" + Studen1.score + " | " + "ได้เกรด :"
                                                + Studen1.calculateGrade());

                Student Studen2 = new Student();
                Studen2.name = "P";
                Studen2.score = 50;

                System.out.println(
                                "ชื่อ :" + Studen2.name + " | " + "ได้คะแนน :" + Studen2.score + " | " + "ได้เกรด :"
                                                + Studen2.calculateGrade());

                Student Studen3 = new Student();
                Studen3.name = "tom";
                Studen3.score = 70;

                System.out.println(
                                "ชื่อ :" + Studen3.name + " | " + "ได้คะแนน :" + Studen3.score + " | " + "ได้เกรด :"
                                                + Studen3.calculateGrade());
        }
}