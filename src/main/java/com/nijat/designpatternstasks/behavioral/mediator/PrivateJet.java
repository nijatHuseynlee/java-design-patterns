package com.nijat.designpatternstasks.behavioral.mediator;

public class PrivateJet extends Aircraft {
    public PrivateJet(AirTrafficMediator mediator, String callSign) {
        super(mediator, callSign);
    }

    @Override
    public void land() {
        System.out.println("[PrivateJet] " + callSign + ": Private aircraft arriving.");
        mediator.notify(this, "landed");
    }

    @Override
    public void takeoff() {
        System.out.println("[PrivateJet] " + callSign + ": Private aircraft departing.");
        mediator.notify(this, "departed");
    }
}
