public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(boolean condition, String message) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + message);
        } else {
            failed++;
            System.out.println("FAIL: " + message);
        }
    }

    public static void main(String[] args) {
        Artist a1 = new Artist("Sadraddin", "pop", 2018);
        Artist a2 = new Artist(null, "", 1800);

        Song s1 = new Song("Tagir", a1, 185);
        Song s2 = new Song("Aiga", a1, 210);
        Song s3 = new Song(null, null, -5);

        Playlist p = new Playlist("Workout", 3);

        check(a1.getName().equals("Sadraddin"), "Artist name");
        check(a1.isActiveIn(2020), "Active artist");
        check(a1.isActiveIn(2018), "Debut year boundary");

        check(a2.getName().equals("Unknown artist"), "Invalid name");
        check(a2.getGenre().equals("other"), "Invalid genre");
        check(a2.getDebutYear() == 0, "Invalid debut year");

        check(s1.duration().equals("3:05"), "Song duration");
        check(s3.getTitle().equals("Untitled"), "Invalid title");
        check(s3.getSeconds() == 0, "Invalid seconds");
        check(s1.likeRate() == 0.0, "Zero plays");

        s1.play();
        s1.play();
        s1.like();

        check(s1.likeRate() == 0.5, "Like rate");
        check(s1.like() && !s1.like(), "Like limit");

        check(p.add(s1), "Add song");
        check(!p.add(s1), "Duplicate song");
        check(!p.add(null), "Null song");

        p.add(s2);

        check(p.totalSeconds() == 395, "Total seconds");
        check(p.mostPlayed() == s1, "Most played song");

        Song[] copy = p.getSongs();
        copy[0] = null;

        check(p.get(0) == s1, "Array copy protection");

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}