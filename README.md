# Assignment 2 · Playlist

## 1. What the program does

This Java program sorts songs into playlists, and counts how many times a song has been played and liked. A song is linked to one artist and can be in many playlists. The demo shows Workout playing Tagir twice and Chill playing it once, so both playlists have 3 plays. The program also moves and removes songs, find the most played song and reports the total playing time.

![Playlist aggregates songs, and each song has one artist](docs/classes.png)

## 2. How to compile and run

Use JDK 17 or newer. Open a terminal in the folder containing `src` and run these commands.

```sh
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Main output

After removing Akpen Birge, Workout has two songs left and its duration drops from 9:50 to 6:35.

![Main output showing the shared song, playback totals, reordering and removal](docs/screenshots/main.png)

### Test results

All 18 checks passed. They cover normal cases, boundary values and invalid input, including an attempt to change the playlist through a returned array.

![LabTests output showing 18 passed and 0 failed](docs/screenshots/tests.png)

## 3. Design and debugging

### Why can getArtist() return the same object?

An Artist has three private final fields and no setter methods. The code that calls `getArtist()` can read the artist's name, genre and year of debut, but it can't change them.

### Why does getSongs() return a new array?

The array contains the order of the songs. If the caller could set an entry in the original array to null, then the playlist would have a hole but the count would still be the same. It copies the occupied slots into a new array. In the demo, when you set `copy[0] = null`, Aiga is still first in Workout. The two arrays still reference the same Song objects, so the play counts are still in sync.

### Why is the relationship between Playlist and Song an aggregation?

In a playlist, aggregation is used because songs can exist outside a playlist. When you delete a playlist, the songs in the playlist are not deleted and can still be used in other playlists.

### One bug and its fix

In the Song constructor I used `seconds <= 1 && seconds >= 3600` initially. No number can satisfy both conditions so a valid duration such as 185 seconds would be stored as zero. I modified the condition to `seconds >= 1 && seconds <= 3600`. Now the duration test shows 185 seconds as `3:05`.

## 4. AI use

I used ChatGPT to explain the Java concepts, to go through my code and to help me fix the errors in Artist, Song and Playlist. It suggested implementations of various methods and provided the code for Main and LabTests. ChatGPT Codex produced the UML diagram and this README from the project and ran the tests.
