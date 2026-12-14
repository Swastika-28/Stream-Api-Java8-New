package q6;


//separate even and odd

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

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
