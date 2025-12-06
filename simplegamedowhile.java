import java.util.Scanner;
public class simplegamedowhile {
    public static void main(String[] args) {
        int max=100;
        int min=1;
        char ch;
        Scanner sc=new Scanner(System.in);
        do{
            int randomnumber=(int)(min+Math.random()*(max-min));
            System.out.println("Enter a number between 1 to 100:");
            int number=sc.nextInt();
            if(number==randomnumber){
                System.out.println("Your guess is correct");
            }
            else if (number>randomnumber) {
                System.out.println("Your guess is higher then the number.");


            }
            else{
                System.out.println("Your guess is lower than the number");


            }
            System.out.println("Press uppercase G or lowercase g to Guess again!");
            ch=sc.next().charAt(0);
        }
        while(ch=='G'|| ch=='g');
    }
}
