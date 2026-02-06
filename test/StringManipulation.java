package test;
import java.util.Scanner;
public class StringManipulation {
    public static void manipulateString(int n, String str) {
        StringBuilder result = new StringBuilder();

        for(int i = 0; i < n; i++) {
            result.append(str);
        }
        String fs = result.toString().toUpperCase();
        System.out.println(fs);

        System.out.println("Length: "+ fs.length());

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        String str = sc.nextLine();

        manipulateString(n, str);
    }
}
