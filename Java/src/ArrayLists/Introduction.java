package ArrayLists;
// THE MAIN DIFFERENCE BETWEEN ARRAYS AND ARRAYLISTS IS MEMORY MANAGEMENT.
// ARRAYS ARE STATIC, MEANING THEIR SIZE MUST BE DEFINED AT INITIALIZATION AND CANNOT BE CHANGED LATER.
// ARRAYS CAN STORE BOTH PRIMITIVE DATA TYPES (INT, FLOAT) AND OBJECTS.
// IN JAVA, BOTH ARRAYS AND ARRAYLISTS ARE STORED IN HEAP MEMORY. ONLY THE REFERENCE VARIABLES POINTING TO THEM LIVE ON THE STACK.

// ARRAYLISTS ARE DYNAMIC, ALLOWING YOU TO APPEND AS MANY ELEMENTS AS NEEDED BECAUSE THEIR MEMORY IS VARIABLE.
// ARRAYLISTS CAN ONLY STORE OBJECTS (WRAPPER CLASSES), NOT PRIMITIVES.
// INTERNALLY, ARRAYLISTS STILL USE ARRAYS, BUT THEY AUTOMATICALLY RESIZE AND REALLOCATE MEMORY WHEN FULL.

// CORE ARRAYLIST OPERATIONS:
// 1) ADD: HOW TO APPEND (AT THE END OR AT A SPECIFIC INDEX).
// 2) GET: HOW TO ACCESS AN ELEMENT BY INDEX.
// 3) SET: HOW TO MODIFY OR ALTER AN EXISTING ELEMENT.
// 4) REMOVE: HOW TO DELETE AN ELEMENT.
// 5) ITERATE: HOW TO TRAVERSE THE LIST USING LOOPS.
// 6) CONTAINS : HOW TO CHECK IF A VALUE IS IN THE ARRAYLIST OR NOT

import java.util.ArrayList;
import java.util.Collections;

public class Introduction {
    public static void main(String[] args) {
        // ArrayLists are built for objects, so we must use Wrapper Classes (Integer, Float, String) instead of primitives (int, float).
        ArrayList<Integer> list = new ArrayList<Integer>(); 
        
        // The diamond operator <> infers the type automatically.
        ArrayList<String> list2 = new ArrayList<>(); 

        // 1. Add Elements: list.add(value) appends to the end.
        list.add(100);
        list.add(300);
        list.add(200);
        System.out.println("Added 3 elements in the list: " + list);

        // 2. Get Elements: list.get(index) retrieves the value at the specified position.
        System.out.println("Number at index 0: " + list.get(0));
        System.out.println("Number at index 1: " + list.get(1));
        System.out.println("Number at index 2: " + list.get(2));

        // Add element at a specific index: list.add(index, value) shifts existing elements to the right.
        list.add(0, 0);
        System.out.println("Updated List (insert at index 0): " + list);

        // 3. Set Element: list.set(index, value) replaces the existing value at that index.
        list.set(0, 1);
        System.out.println("Updated List (set index 0 to 1): " + list);

        // 4. Delete: list.remove(index) removes the element and shifts subsequent elements to the left.
        list.remove(0);
        System.out.println("Updated List (delete index 0): " + list);

        // We can remove by value as well
        list.remove(Integer.valueOf(200));
        System.out.println("Updated List (delete by value): " + list);

        // for Strings, custom classes, linked lists we can just pass the value without the ValueOF and it works

        // Size: list.size() returns the current number of elements (equivalent to .length for arrays).
        System.out.println("Size of the current ArrayList: " + list.size());

        // 5. Iteration: Using enhanced for-loops (or standard for-loops) to traverse.
        for (int num : list) {
            if (num % 3 == 0) {
                System.out.println("Divisible by 3: " + num);
            }
        }

        // Sorting: Collections.sort(list) sorts dynamically. (Arrays use Arrays.sort(array)).
        Collections.sort(list);
        System.out.println("Sorted ArrayList: " + list);

        // 6. Contains : returns true if its present in the array list
        System.out.println(list.contains(300));
    }
}
