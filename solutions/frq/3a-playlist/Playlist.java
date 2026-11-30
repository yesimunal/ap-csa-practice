import java.util.ArrayList;

public class Playlist {
    private ArrayList<Song> songs;

    public Playlist(ArrayList<Song> songs) {
        this.songs = songs;
    }

    public ArrayList<Song> getSongs() {
        return songs;
    }

    /** Removes all songs by artist and returns their total length in seconds. */
    public int removeArtist(String artist) {
        int total = 0;
        for (int i = songs.size() - 1; i >= 0; i--) {
            if (songs.get(i).getArtist().equals(artist)) {
                total += songs.get(i).getSeconds();
                songs.remove(i);
            }
        }
        return total;
    }
}
