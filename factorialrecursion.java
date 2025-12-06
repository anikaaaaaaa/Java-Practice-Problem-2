public class factorialrecursion {
    public static void main(String[] args) {
       int result=factorial(4);
        System.out.println("Factorial is :"+result);
    }
    public static int factorial(int num){
        int fact=1;
        if(num==0){
            return 1;
        }
        return num*factorial(num-1);
    }
}
