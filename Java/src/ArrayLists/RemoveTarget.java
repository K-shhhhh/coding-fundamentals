package ArrayLists;
import java.util.ArrayList;
import java.util.List;

// YOU ARE GIVEN AN ARRAYLIST OF INTEGERS AND A SPECIFIC TARGET NUMBER. YOU MUST REMOVE EVERY OCCURRENCE OF THAT TARGET NUMBER FROM THE LIST, 
// AND THEN RETURN THE MODIFIED LIST.

// INPUT LIST: [10, 20, 10, 10, 30]
// TARGET: 10
// EXPECTED OUTPUT: [20, 30]

// HINT: REMEMBER THAT AN ARRAYLIST DYNAMICALLY SHIFTS EVERY ELEMENT TO THE LEFT THE EXACT MOMENT YOU DELETE SOMETHING. 
// THINK ABOUT HOW THAT SHIFT AFFECTS YOUR LOOP COUNTER IF YOU ARE MOVING FORWARDS.

public class RemoveTarget {
    public static void main(String[] args){
        ArrayList<Integer> nums = new ArrayList<>(List.of(10,20,10,10,30));

        int target = 10;

        for (int i = 0;i<nums.size();i++){
            if (nums.get(i) == target){
                nums.remove(i);
                i--;
            }
        }

        System.out.println(nums);
    }
}
