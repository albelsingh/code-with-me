package org.java.util;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

public class DellHackerrankProb {
    //dabbcabcd
    public static int countSubStringContainAllChars(String str){
        String leastSubStr="";
        List<String> sortedUnique = Stream.of(str.split("")).distinct().sorted().collect(toList());
        System.out.println(sortedUnique);
        for(int i=0;i<str.length();i++){
            for(int j=i+1;j<=str.length();j++){
                String subStr=str.substring(i,j);
                List<String> sortedSubString = Stream.of(subStr.split("")).distinct().sorted().collect(toList());
                if(sortedSubString.equals(sortedUnique) && (leastSubStr.isEmpty() || sortedSubString.size()<leastSubStr.length())){
                    System.out.println("Sub String is "+subStr);
                    leastSubStr=subStr;
                }
            }
        }
    return leastSubStr.length();
    }
        public static void main(String[] args) {
            String s="dabbcabcd";
            System.out.println("length of str "+countSubStringContainAllChars(s));
        }
}
