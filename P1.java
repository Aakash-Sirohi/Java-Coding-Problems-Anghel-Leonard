/*
 * 
 * Problem Title - Counting duplicate characters
 * Problem Statement - Write a program that counts duplicate characters from a given String
 *  
 */

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;


public class P1 {
    

    public static Map<Character,Integer> countingDuplicateCharactersNonFunctional(String s){
        Map<Character,Integer> res = new HashMap<>();

        for(int i = 0;i<s.length();i++){
            if(res.containsKey(s.charAt(i)) == false){
                res.put(s.charAt(i), 1);
            }else {
                res.put(s.charAt(i), res.get(s.charAt(i)) + 1);
            }
        }

        return res;
    }
    public static Map<Character,Long> countingDuplicateCharactersFunctional(String s){
        Map<Character , Long > res = s.chars().mapToObj(c -> (char)(c)).collect(Collectors.groupingBy(c->c , Collectors.counting()));
        return res;
    }

    public static void main(String[] args) {
        System.out.println(countingDuplicateCharactersNonFunctional("Aakash Sirohi"));
        System.out.println(countingDuplicateCharactersFunctional("Aakash Sirohi"));
    }
}
