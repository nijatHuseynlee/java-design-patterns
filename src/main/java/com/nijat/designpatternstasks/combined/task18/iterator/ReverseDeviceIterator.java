package com.nijat.designpatternstasks.combined.task18.iterator;

import com.nijat.designpatternstasks.combined.task18.factory.SmartDevice;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class ReverseDeviceIterator implements DeviceIterator {
    private List<SmartDevice> list = new ArrayList<>();
    private int index;

    public ReverseDeviceIterator(List<SmartDevice> list) {
        this.list = list;
        index = list.size();
    }

    @Override
    public boolean hasNext() {
        return index > 0;
    }

    @Override
    public SmartDevice next() {
        if(!hasNext()) {
            throw new NoSuchElementException("Element not found");
        }

        index--;

        return list.get(index);
    }
}
