package com.nijat.designpatternstasks.behavioral.iterator;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private final List<Song> list = new ArrayList<>();

    public void addSong(Song song) {
        list.add(song);
    }

    public SongIterator<Song> createSequentialIterator() {
        return new SongSequentialIterator(list);
    }

    public SongIterator<Song> createReverseIterator() {
        return new SongReverseIterator(list);
    }
}
