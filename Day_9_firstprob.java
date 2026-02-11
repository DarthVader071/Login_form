import java.util.ArrayList;
import java.util.Scanner;

public class Day_9_firstprob{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> student_marks=new ArrayList<>();
        int x;
        boolean choice=true;
        while (choice==true) {
            System.out.println("Enter the Student marks to be stored:");
            x = sc.nextInt();
            student_marks.add(x);
            System.out.println("Do you want to add more marks?y/n");
            String ch = sc.next();
            if (ch.equals("y")){
                continue;
            }
            else{
                choice = false;
                break;
            }
        }
        System.out.println("Marks list: "+student_marks);
    }
}
