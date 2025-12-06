import java.util.Scanner;

public class checkprime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number =5;
        boolean check = checkprimenumber(number);
        if(check){
            System.out.println("It is a prime number");
        }
        else{
            System.out.println("It is not a prime number");
        }

    }
    public static boolean checkprimenumber(int num){
        boolean flag = true;
        for(int i =2;i<num;i++){
            if(num%i==0){
                flag=false;
                break;
            }
        }
        if (flag){
            return true;

        }
        else{
            return false;
        }

    }
}
