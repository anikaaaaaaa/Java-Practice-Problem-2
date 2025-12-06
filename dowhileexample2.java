import java.util.Scanner;

public class dowhileexample2 {
    public static void main(String[] args) {
        char ch;
        Scanner sc=new Scanner(System.in);
        int max=0;
        int min=999;
        do{
            System.out.println("Enter a number:");
            int number=sc.nextInt();
            if(min>number){
                min=number;
            }
            else if (max<number) {
                max=number;
            }

            System.out.println("Do you want to continue?Y/N");
            ch=sc.next().charAt(0);


        }

        while(ch=='Y');
        System.out.println("The maximum number is:"+max);
        System.out.println("The minimum number is:"+min);

    }

}
