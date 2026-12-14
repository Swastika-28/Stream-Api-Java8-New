package q3;

//Second largest of a list and show it as integer not as a list

import java.util.*;

public class Main {
    public static void main(String[] args){
        List<Integer> nums=new ArrayList<>(Arrays.asList(1,5,4,3,6,5,6));
        Optional<Integer> res=nums.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
        if(res.isEmpty()){
            System.out.println("none");
        }
        else{
            System.out.println(res.get());
        }
    }

}
