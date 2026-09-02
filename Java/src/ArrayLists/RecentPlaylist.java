package ArrayLists;
import java.util.ArrayList;
import java.util.List;

// YOU ARE BUILDING A MUSIC PLAYER'S "RECENTLY PLAYED" QUEUE. YOU ARE GIVEN AN ARRAYLIST OF STRINGS REPRESENTING THE CURRENT PLAYLIST, AND A STRING REPRESENTING A NEW SONG 
// THAT WAS JUST PLAYED.

// IF THE NEW SONG IS ALREADY ANYWHERE IN THE PLAYLIST, YOU MUST REMOVE THE OLD ENTRY, AND APPEND THE SONG TO THE VERY END (SO IT IS THE MOST RECENT). IF IT IS NOT IN THE PLAYLIST, JUST APPEND IT TO THE END.

// INPUT LIST: ["SONG A", "SONG B", "SONG C"]
// NEW SONG: "SONG B"
// EXPECTED OUTPUT: ["SONG A", "SONG C", "SONG B"]

public class RecentPlaylist {
    public static void main(String[] args){
        
        ArrayList<String> playlist = new ArrayList<>(List.of("SONG A", "SONG B", "SONG C"));

        String new_song = "SONG D";

        if (playlist.contains(new_song)) { // searches the whole list, if found, returns true
            playlist.remove(new_song); // Removes by value, no index needed
        }

        playlist.add(new_song); // adds to the end

        System.out.println("Updated Playlist: " + playlist);
    }
}
