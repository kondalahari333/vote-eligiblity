//vote eligibility if age is greater than 18 eligible else not eligible
import java.util.*;
public class vote {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter age:");
        int age=sc.nextInt();
        if(age>=18){
            System.out.println("eligible to vote");
        }
        else if(age<18){
            System.out.println("Not eligible to vote.");
        }
        else{
            System.out.println("Invalid");
        }
    }
}
