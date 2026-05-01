package com.nijat.designpatternstasks.behavioral.iterator;

public class MainApp {
    public static void main(String[] args) {
        // Create playlist
        Playlist playlist = new Playlist();
        playlist.addSong(new Song("Bohemian Rhapsody", "Queen"));
        playlist.addSong(new Song("Hotel California", "Eagles"));
        playlist.addSong(new Song("Stairway to Heaven", "Led Zeppelin"));
        playlist.addSong(new Song("Imagine", "John Lennon"));

        System.out.println();

        // Sequential iteration
        System.out.println("=== Playing Forward ===");
        SongIterator<Song> sequential = playlist.createSequentialIterator();
        while (sequential.hasNext()) {
            Song song = sequential.next();
            System.out.println("Playing: " + song.getTitle() + " by " + song.getArtist());
        }

        System.out.println();

        // Reverse iteration
        System.out.println("=== Playing Backward ===");
        SongIterator<Song> reverse = playlist.createReverseIterator();
        while (reverse.hasNext()) {
            Song song = reverse.next();
            System.out.println("Playing: " + song.getTitle() + " by " + song.getArtist());
        }
    }
}
