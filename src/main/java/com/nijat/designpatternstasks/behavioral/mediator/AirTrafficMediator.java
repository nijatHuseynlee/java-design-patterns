package com.nijat.designpatternstasks.behavioral.mediator;

public interface AirTrafficMediator {
    void requestLanding(Aircraft aircraft);
    void requestTakeoff(Aircraft aircraft);
    void notify(Aircraft aircraft, String event);
}
