package ArrayLists;
import java.util.ArrayList;

// Q). You are given a static array of integers nums. Extract all the even numbers from this array, 
// store them in a dynamically sized ArrayList, and return the final list.
// Input: nums = [1, 2, 3, 4, 5, 6, 7, 8]
// EXPECTED OUTPUT: [2, 4, 8]

public class FilterEven {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6, 7, 8};

        ArrayList<Integer> even = new ArrayList<>();

        for (int n : nums){
            if (n%2==0){
                even.add(n);
            } 
        }
        
        System.out.println("Even Integers : " + even);
    }
}
