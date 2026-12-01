
import java.util.*;
public class anagram
{
    private static boolean checkAnagram(String s , String t)
    {
        if (s.length() != t.length()) return false ;
        Map<Character , Integer> mpp = new HashMap<>();

        for (char c : s.toCharArray())
        {
            mpp.put(c,mpp.getOrDefault(c,0)+1);
        }
        
        for (char c : t.toCharArray())
        {
            if(!mpp.containsKey(c) ||  mpp.get(c)==0)
            {
                return false ;
            }
            mpp.put(c,mpp.get(c)-1);
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int c ;

        String s = sc.nextLine();
        String t = sc.nextLine();


        sc.close();
    }
}