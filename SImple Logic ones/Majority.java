package JAVA;

// Majority of an element means if an element is present in an array for more than n/2 times, 
//  where n is the length of the Array
//  Array = {3, 3, 4, 2, 4, 4, 2, 4, 4} => 4

import java.util.*;
public class Majority{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            int  l = sc.nextInt();
            arr[i] = l;
        }
        Arrays.sort(arr);
        int k = (n/2);
        HashMap<Integer,Integer> mp = new HashMap<>();
        int count = 1 ; //element is present atleast once so start at 1  
        int j = 0 ;
        for(int i = 1 ; i < n ; i++)
        {
            if(arr[i] == arr[i-1])
            {
                count++;
                if(count > (n/2)){
                 System.out.println(arr[i-1]);
                 break;
            }
            }else{
                count = 1 ; 
            }
            
        }
    }
}
/* Hashmap approach

import java.util.*;

public class Majority {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {

            int num = sc.nextInt();

            map.put(num, map.getOrDefault(num, 0) + 1);

            if (map.get(num) > n / 2) {
                System.out.println(num);
                return;
            }
        }

        System.out.println("No Majority Element");
    }
}

*/