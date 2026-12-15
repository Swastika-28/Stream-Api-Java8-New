package q2;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//Square of odd numbers in a list
//input:[1,2,3,4,5]
//output:[1, 9, 25]


public class Main {
    public static void main(String[] args){
        List<Integer> nums=new ArrayList<>(Arrays.asList(1,2,3,4,5));
        List<Integer> res=nums.stream()
                .filter((n)->{
                    return n%2!=0;
                })
                .map(n->n*n)
                .collect(Collectors.toList());
        System.out.println(res);
    }

}
