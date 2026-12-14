package q4;

//Remove duplicates and print in desc order

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args){
        List<Integer> nums=new ArrayList<>(Arrays.asList(1,2,3,2,3,4,5,4,2,1));
        List<Integer> res=nums.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println(res);

    }
}
