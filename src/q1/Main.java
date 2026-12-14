package q1;

import java.util.*;
import java.util.stream.Collectors;

// Show Duplicate numbers in a list


public class Main {
    public static void main(String[] args){
        List<Integer> nums=new ArrayList<>(Arrays.asList(1,2,3,4,2,3,5,1));
        Set<Integer> seen=new HashSet<>();
        List<Integer> res=nums.stream()
                .filter((n)->!seen.add(n))
                .collect(Collectors.toList());
        System.out.println(res);
    }
}
