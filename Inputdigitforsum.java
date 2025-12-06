import java.util.Scanner;

public class Inputdigitforsum {
    public static void main(String[] args) {
        int sum=0;
        System.out.println("Input a number:");
        Scanner sc=new Scanner(System.in);

        while(true){
            int number=sc.nextInt();
            if(number==-1){
                System.out.println("Stop");
                break;
            }
            sum=sum+number;
            System.out.println("The sum is:"+sum);
            System.out.println("Input a new number:");
        }
        sc.close();
    }
}
