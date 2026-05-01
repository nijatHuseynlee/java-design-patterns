package com.nijat.designpatternstasks.structural.proxy2;

public class ProxyImage implements Image {
    private RealImage realImage;
    private String filename;

    public ProxyImage(String filename) {
        this.filename = filename;
    }

    @Override
    public void display() {
//        if(realImage == null) {
//            realImage = new RealImage(filename);
//        }

        if(realImage == null) {
            synchronized(this) {  // Double-checked locking
                if(realImage == null) {
                    realImage = new RealImage(filename);
                }
            }
        }

        realImage.display();
    }
}
