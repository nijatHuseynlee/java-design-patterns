package com.nijat.designpatternstasks.combined.task18.factory;

public class SecurityCamera extends SmartDevice {
    private boolean isRecording;

    public SecurityCamera(String name) {
        super(name);
    }

    @Override
    public void turnOff() {
        isRecording = false;
        super.turnOff();
    }

    public void startRecording() {
        if(!status) {
            throw new IllegalStateException("Camera must be ON to record");
        }

        isRecording = true;
        System.out.println("[" + name + "] recording started");
    }

    public void stopRecording() {
        isRecording = false;
    }
}
