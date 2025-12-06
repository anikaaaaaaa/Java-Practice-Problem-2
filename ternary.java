public class ternary{
    private static String isage;

    public static void main(String[] args) {
        int age = 18;
        String isage= (age<=18)?"Voter is eligible" : "Voter is not eligible";
        System.out.println(isage);
    }
}