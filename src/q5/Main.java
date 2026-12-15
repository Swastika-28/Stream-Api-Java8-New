package q5;

import java.util.*;
import java.util.stream.Collectors;


//Print second and third-largest number as list
//input:[1, 5, 4, 3, 6, 5, 6]
//output:[3,4]

public class Main {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>(Arrays.asList(1, 5, 4, 3, 6, 5, 6));
        List<Integer> res = nums.stream()
                .sorted()
                .skip(1)
                .limit(2)
                .collect(Collectors.toList());
        System.out.println(res);
    }
}
