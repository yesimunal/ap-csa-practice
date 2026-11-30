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
        // TODO
        return 0;
    }
}
