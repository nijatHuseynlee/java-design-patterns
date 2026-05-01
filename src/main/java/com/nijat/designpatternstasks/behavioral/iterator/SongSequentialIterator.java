package com.nijat.designpatternstasks.behavioral.iterator;

import java.util.List;
import java.util.NoSuchElementException;

class SongSequentialIterator implements SongIterator<Song> {
    private final List<Song> list;
    private int index = 0;

    public SongSequentialIterator(List<Song> list) {
        this.list = list;
    }

    @Override
    public boolean hasNext() {
        return index < list.size();
    }

    @Override
    public Song next() {
        if(!hasNext()) {
            throw new NoSuchElementException();
        }

        Song song = list.get(index);
        index++;

        return song;
    }
}
