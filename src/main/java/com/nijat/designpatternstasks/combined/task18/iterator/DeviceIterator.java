package com.nijat.designpatternstasks.combined.task18.iterator;

import com.nijat.designpatternstasks.combined.task18.factory.SmartDevice;

public interface DeviceIterator {
    public boolean hasNext();

    public SmartDevice next();
}
