import java.util.Scanner;

public class matchwithrandomnumber {
    public static void main(String[] args) {
        int min=1;
        int max=10;
        System.out.println("Enter a number:");
        Scanner sc=new Scanner(System.in);

        int random_firstnumber=(int)(min+Math.random()*(max-min));
        int random_Secondnumber=(int)(min+Math.random()*(max-min));
        int count=0;
        for(int i=0;i<=10;i++){
            int number=sc.nextInt();
            if(random_firstnumber==number||random_Secondnumber==number){

                count+=1;
                System.out.println("Matched");
                System.out.println(count);

            }
            else{
                System.out.println("Doesn't matched");
            }
            System.out.println("Enter the next number:");


        }
        sc.close();


    }

}
