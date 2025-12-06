public class findFactorial {
    public static void main(String[] args) {
        int num=calculateFactorial(6);
        System.out.println("Factorial is:"+num);
    }
    public static int calculateFactorial(int number){
        int fact=1;
        for(int i=1;i<=number;i++){
            fact=fact*i;
        }
        return fact;
    }
}
