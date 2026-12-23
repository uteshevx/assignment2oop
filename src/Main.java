public class Main {
    public static void main(String[] args) {
        Artist a1 = new Artist("Sadraddin", "pop", 2018);
        Artist a2 = new Artist("Moldanazar", "indie", 2013);

        Song s1 = new Song("Tagir", a1, 185);
        Song s2 = new Song("Aiga", a1, 210);
        Song s3 = new Song("Akpen Birge", a2, 195);
        Song s4 = new Song("Mahabbat", a2, 240);

        Artist invalidArtist = new Artist(null, "", 1800);
        Song invalidSong = new Song(null, null, -50);

        System.out.println(a1);
        System.out.println(a2);
        System.out.println(invalidArtist);
        System.out.println(invalidSong);

        Playlist p1 = new Playlist("Workout", 5);
        Playlist p2 = new Playlist("Chill", 5);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3);
        p2.add(s1);
        p2.add(s4);

        p1.playAll();
        p1.playAll();
        p2.playAll();

        s1.like();
        s1.like();
        s2.like();
        s4.like();

        p1.printReport();
        p2.printReport();

        System.out.println("Same object: " + (p1.get(0) == p2.get(0)));
        System.out.println("Workout plays: " + p1.get(0).getPlays());
        System.out.println("Chill plays: " + p2.get(0).getPlays());

        System.out.println("Most played: " + p1.mostPlayed());

        p1.moveUp(1);
        p1.printReport();

        Song removed = p1.remove(2);
        System.out.println("Removed: " + removed.getTitle());
        p1.printReport();

        Song[] copy = p1.getSongs();
        copy[0] = null;

        System.out.println("Copy first song: " + copy[0]);
        System.out.println("Original first song: " + p1.get(0).getTitle());
    }
}