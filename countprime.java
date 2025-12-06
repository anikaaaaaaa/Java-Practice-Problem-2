import java.util.Scanner;

public class countprime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count=0;
        for (int i = 2; i <= 100; i++) {
          boolean a= number(i);
          if(a){
              System.out.println(i);
              count=count+1;

        }
        }
        System.out.println("The number is "+count);
    }
    public static boolean number(int num){
        boolean flag=true;
        for(int i=2;i<num;i++){
            if(num%i==0){
                flag=false;
                break;
            }
        }
        if(flag){
            return true;
        }
        else{
          return false;
        }
    }
}
