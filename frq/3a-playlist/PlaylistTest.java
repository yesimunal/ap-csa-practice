import java.util.ArrayList;

public class PlaylistTest {
    static int failures = 0;

    static void check(String name, Object expected, Object actual) {
        if (expected == null ? actual == null : expected.equals(actual)) {
            System.out.println("PASS  " + name);
        } else {
            System.out.println("FAIL  " + name + "   expected: " + expected + "   got: " + actual);
            failures++;
        }
    }

    static void close(String name, double expected, double actual) {
        check(name, true, Math.abs(expected - actual) < 0.001);
        if (Math.abs(expected - actual) >= 0.001) {
            System.out.println("      expected about " + expected + " but got " + actual);
        }
    }

    public static void main(String[] args) throws Exception {
        ArrayList<Song> list = new ArrayList<Song>();
        list.add(new Song("Yellow", "Coldplay", 266));
        list.add(new Song("Fix You", "Coldplay", 295));
        list.add(new Song("Halo", "Beyonce", 261));
        list.add(new Song("Clocks", "Coldplay", 307));
        Playlist p = new Playlist(list);
        check("removeArtist Coldplay total", 868, p.removeArtist("Coldplay"));
        check("remaining songs", "[Halo]", "" + p.getSongs());
        check("removeArtist missing artist", 0, p.removeArtist("Adele"));
        check("list unchanged", "[Halo]", "" + p.getSongs());
        ArrayList<Song> list2 = new ArrayList<Song>();
        list2.add(new Song("A", "X", 10));
        list2.add(new Song("B", "Y", 20));
        list2.add(new Song("C", "X", 30));
        list2.add(new Song("D", "Y", 40));
        Playlist q = new Playlist(list2);
        check("removeArtist Y", 60, q.removeArtist("Y"));
        check("order kept", "[A, C]", "" + q.getSongs());

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
