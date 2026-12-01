import java.util.Scanner;

public class CharRepeat {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int count = 1;

        for (int i = 1; i < s.length(); i++) {

            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                System.out.print(s.charAt(i - 1) + "" + count);
                count = 1;
            }
        }

        // Print the last character group
        System.out.print(s.charAt(s.length() - 1) + "" + count);

        sc.close();
    }
}