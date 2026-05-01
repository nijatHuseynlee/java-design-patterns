# Task 16: Playlist Navigator

## Problem

You are building a music streaming application. The playlist is stored internally as an array, but you need to provide different ways to traverse it without exposing the internal structure. Currently, clients access the array directly:

```java
public class Playlist {
    private Song[] songs = new Song[100];
    private int count = 0;

    public void addSong(Song song) {
        songs[count++] = song;
    }

    // Exposes internal structure - bad!
    public Song[] getSongs() {
        return songs;
    }

    public int getCount() {
        return count;
    }
}

// Client code - tightly coupled to array implementation
Playlist playlist = new Playlist();
Song[] songs = playlist.getSongs();
for (int i = 0; i < playlist.getCount(); i++) {
    System.out.println(songs[i].getTitle());
}
```

**Problems:**
- Client knows internal structure (array)
- Cannot change internal structure without breaking clients
- No support for different traversal methods (reverse, shuffle)
- Traversal logic scattered across client code

## Requirements

Design a playlist system where:

1. Clients can iterate through songs without knowing internal structure
2. Support multiple iteration methods:
   - **Sequential**: First to last
   - **Reverse**: Last to first
3. Easy to add new iteration methods without modifying Playlist
4. Standard iterator interface with `hasNext()` and `next()` methods
5. Playlist can use any internal structure (array, list, etc.) - clients don't care

## Expected Components

- `Song`: Simple class with title and artist
- `SongIterator` (interface): Iterator with `hasNext()` and `next()` methods
- `Playlist`: Collection that creates iterators
- `SequentialIterator`: Iterates first to last
- `ReverseIterator`: Iterates last to first

## Expected Usage

```java
// Create playlist
Playlist playlist = new Playlist();
playlist.addSong(new Song("Bohemian Rhapsody", "Queen"));
playlist.addSong(new Song("Hotel California", "Eagles"));
playlist.addSong(new Song("Stairway to Heaven", "Led Zeppelin"));
playlist.addSong(new Song("Imagine", "John Lennon"));

// Sequential iteration
System.out.println("=== Playing Forward ===");
SongIterator sequential = playlist.createSequentialIterator();
while (sequential.hasNext()) {
    Song song = sequential.next();
    System.out.println("Playing: " + song.getTitle() + " by " + song.getArtist());
}
// Output:
// === Playing Forward ===
// Playing: Bohemian Rhapsody by Queen
// Playing: Hotel California by Eagles
// Playing: Stairway to Heaven by Led Zeppelin
// Playing: Imagine by John Lennon

// Reverse iteration
System.out.println("=== Playing Backward ===");
SongIterator reverse = playlist.createReverseIterator();
while (reverse.hasNext()) {
    Song song = reverse.next();
    System.out.println("Playing: " + song.getTitle() + " by " + song.getArtist());
}
// Output:
// === Playing Backward ===
// Playing: Imagine by John Lennon
// Playing: Stairway to Heaven by Led Zeppelin
// Playing: Hotel California by Eagles
// Playing: Bohemian Rhapsody by Queen
```

## Bonus Challenge (Optional)

Implement a `ShuffleIterator` that iterates in random order (each song played exactly once).

## Constraints

- Iterators must not expose internal collection structure
- Each iterator maintains its own position
- Multiple iterators can exist simultaneously on same playlist
- `next()` should throw `NoSuchElementException` if no more elements

## Hints

None - you already know this is the Iterator pattern. Focus on clean implementation.
