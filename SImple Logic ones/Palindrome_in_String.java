/* Find the palindrome words from the sentence and print them and also count
 * 
 * Input:
 * ----------------
 * My name is nitin and I can speak malayalam
 * 
 * Output:
 * ----------------
 * nitin
 * I
 * malayalam
 * 3
 */

import java.util.*;

public class Palindrome_in_String
{
    public static boolean checkPalindrome(String a)
    {
        if (a.length() == 1) return true;
        StringBuilder sb = new StringBuilder(a);
        return sb.reverse().toString().equals(a);
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int ans = 0 ; 
        String s = sc.nextLine();
        s = s.trim()+" ";
        

        StringBuilder sb=new StringBuilder();

        for(int i = 0 ; i < s.length() ;i++)
        {
            char ch = s.charAt(i);
            if( ch==' ')
            {
                if(checkPalindrome(sb.toString()))
                {
                    System.out.println(sb.toString());
                    ans++;
                }
                sb.setLength(0);
            }else{
            sb.append(ch);
            }
        }
        System.out.println(ans);
    }
}