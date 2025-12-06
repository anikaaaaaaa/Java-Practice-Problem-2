import java.util.Scanner;

public class dowhileexample1 {
    public static void main(String[] args) {
        int sum=0;
        char ch;
        Scanner sc=new Scanner(System.in);
        do{
            System.out.println("Enter a number:");
            int number=sc.nextInt();
            sum+=number;
            System.out.println("The sum is:"+sum);
            System.out.println("Do you want to continue?(Y/N)");
            ch=sc.next().charAt(0);
        }
        while(ch=='Y');

        }

}
