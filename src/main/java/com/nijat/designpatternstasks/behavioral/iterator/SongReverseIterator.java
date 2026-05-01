package com.nijat.designpatternstasks.behavioral.iterator;

import java.util.List;
import java.util.NoSuchElementException;

class SongReverseIterator implements SongIterator<Song> {
    private final List<Song> list;
    private int index = 0;

    public SongReverseIterator(List<Song> list) {
        this.list = list;
        index = list.size() - 1;
    }

    @Override
    public boolean hasNext() {
        return index >= 0;
    }

    @Override
    public Song next() {
        if(!hasNext()) {
            throw new NoSuchElementException();
        }

        Song song = list.get(index);
        index--;

        return song;
    }
}
