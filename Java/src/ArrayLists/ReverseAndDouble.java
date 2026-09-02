package ArrayLists;
import java.util.ArrayList;
import java.util.List;

// Q). YOU ARE GIVEN AN ARRAYLIST OF INTEGERS. CREATE A NEW ARRAYLIST. TRAVERSE THE ORIGINAL LIST IN REVERSE ORDER (FROM THE LAST INDEX DOWN TO 0). 
// MULTIPLY EACH NUMBER BY 2, ADD IT TO YOUR NEW ARRAYLIST, AND RETURN THE NEW LIST.

// INPUT LIST: [10, 20, 30]
// EXPECTED OUTPUT: [60, 40, 20]

public class ReverseAndDouble {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>(List.of(10, 20, 30));

        ArrayList<Integer> ans = new ArrayList<>();

        int n = nums.size();

        for (int i = n-1; i >= 0 ; i--){
            ans.add(nums.get(i) * 2);
        }

        System.out.println(ans);
    }
}
