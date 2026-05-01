package com.nijat.designpatternstasks.behavioral.mediator;

public class CargoPlane extends Aircraft {
    public CargoPlane(AirTrafficMediator mediator, String callSign) {
        super(mediator, callSign);
    }

    @Override
    public void land() {
        System.out.println("[Cargo] " + callSign + ": Cargo plane unloading freight.");
        mediator.notify(this, "landed");
    }

    @Override
    public void takeoff() {
        System.out.println("[Cargo] " + callSign + ": Cargo plane carrying freight.");
        mediator.notify(this, "departed");
    }
}
