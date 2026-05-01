package com.nijat.designpatternstasks.behavioral.mediator;

public class CommercialFlight extends Aircraft {
    public CommercialFlight(AirTrafficMediator mediator, String callSign) {
        super(mediator, callSign);
    }

    @Override
    public void land() {
        System.out.println("[Commercial] " + callSign + ": Passengers please prepare for arrival.");
        mediator.notify(this, "landed");
    }

    @Override
    public void takeoff() {
        System.out.println("[Commercial] " + callSign + ": departing. Bon voyage!");
        mediator.notify(this, "departed");
    }
}
