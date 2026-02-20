import java.util.Scanner;

public class rstring {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("string: ");
        String input = sc.nextLine();

        StringBuilder sb = new StringBuilder();

        for (int i = input.length() - 1; i >= 0; i--) {
            sb.append(input.charAt(i));
        }

        System.out.println("reversed: " + sb.toString());

        sc.close();
    }
}