import java.util.Scanner;

public class checkingposorneg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a[] = new int[3];

        for(int i = 0; i < a.length; i++) {
            System.out.println("Enter the " + (i+1) + " number:");
            a[i] = sc.nextInt();
        }

        int num = (a[0] > a[1]) ? (a[0] > a[2] ? a[0] : a[2])
                : (a[1] > a[2] ? a[1] : a[2]);

        System.out.println("The greatest number is " + num);
        sc.close();
    }
}

