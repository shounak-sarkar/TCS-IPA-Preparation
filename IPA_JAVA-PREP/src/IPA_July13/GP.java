/*
 *
  • Problem Statement: Read three integers from the user: the first element of a Geometric Progression (a), the total number of terms (n), and the common ratio (r). Print all elements of the sequence separated by spaces.
• Sample Input: 2 4 3 (First element = 2, Terms = 4, Ratio = 3)
• Sample Output: 2 6 18 54

 */
package IPA_July13;
import java.util.*;
public class GP {
    public static void main(String[] args)  {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(); // first element of GP
        int n = sc.nextInt(); //total number of terms
        int r = sc.nextInt() ; // common ratio
        List<Integer> ans = new ArrayList<>();
        for (int i = 0 ; i < n ; i++)
        {
            ans.add(a);
            a = a * r ; 
        }
        System.out.println(ans);
        }
        
   }

