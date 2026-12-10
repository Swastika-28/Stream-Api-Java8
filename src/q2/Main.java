package q2;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

//Remove duplicate and sort in desc order
//input: [5,3,1,3,2,5,4]
//output:[5,4,3,2,1]
public class Main {
    public static void main(String[] args){
        //List<Integer> nums=List.of(5,3,1,3,2,5,4);
        List<Integer> nums=new ArrayList<>(Arrays.asList(5,3,1,3,2,5,4));
        List<Integer> result = nums.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println(result);
    }
}
