package q6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


//separate even and odd
//input:[1,2,3,4,5,6,7,8]
//output:
//Even :[2, 4, 6, 8]
//Odd :[1, 3, 5, 7]


public class Main {
    public static void main(String[] args){
        List<Integer> nums=new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8));
        List<Integer> even=nums.stream()
                .filter((n)->{
                    return n%2==0;
                })
                .collect(Collectors.toList());
        List<Integer> odd=nums.stream()
                .filter((n)->{
                    return n%2!=0;
                })
                .collect(Collectors.toList());

        System.out.println("Even :" +even);
        System.out.println("Odd :"+odd);
    }
}
