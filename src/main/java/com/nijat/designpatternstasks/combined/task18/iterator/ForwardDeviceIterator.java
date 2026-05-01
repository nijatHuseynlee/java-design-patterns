package com.nijat.designpatternstasks.combined.task18.iterator;

import com.nijat.designpatternstasks.combined.task18.factory.SmartDevice;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class ForwardDeviceIterator implements DeviceIterator {
    private List<SmartDevice> list = new ArrayList<>();
    private int index;

    public ForwardDeviceIterator(List<SmartDevice> list) {
        this.list = list;
        index = 0;
    }

    @Override
    public boolean hasNext() {
        return index < list.size() - 1;
    }

    @Override
    public SmartDevice next() {
        if(!hasNext()) {
            throw new NoSuchElementException("Element not found");
        }
        index++;
        return list.get(index);
    }
}
