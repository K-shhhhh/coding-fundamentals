package ArrayLists;

import java.util.ArrayList;
import java.util.List;

// YOU ARE BUILDING A BASIC "UNDO" FEATURE FOR A TEXT EDITOR. YOU MUST USE AN ARRAYLIST OF STRINGS TO SIMULATE A STACK (LAST-IN, FIRST-OUT).
// WRITE A CLASS WITH TWO METHODS:

// PUSH(STRING WORD): ADDS THE WORD TO THE VERY END OF THE ARRAYLIST.

// POP(): REMOVES AND RETURNS THE VERY LAST WORD IN THE ARRAYLIST. IF THE LIST IS EMPTY, RETURN THE STRING "EMPTY".

// INITIAL STATE: ["HELLO", "WORLD"]
// ACTION 1: PUSH("JAVA") -> LIST BECOMES ["HELLO", "WORLD", "JAVA"]
// ACTION 2: POP() -> RETURNS "JAVA", LIST BECOMES ["HELLO", "WORLD"]

public class UndoHistory {

    ArrayList<String> mylist = new ArrayList<>(List.of("HELLO", "WORLD"));
    public static void main(String[] args){  

        // Create object 
        UndoHistory edit =  new UndoHistory();

        edit.push("Java");
        edit.pop();

    }

    public void push(String word){
        System.out.println(mylist.add(word));
    }

    public void pop(){
        if (mylist.isEmpty()){ // new method to check if list is empty
            System.out.println("EMPTY");
        } else {
            String last_word = mylist.get(mylist.size()-1);
            mylist.remove(mylist.size()-1);
            System.out.println("Last Word : " + last_word);
            System.out.println("After Undo : " + mylist);
        }

    }
}
