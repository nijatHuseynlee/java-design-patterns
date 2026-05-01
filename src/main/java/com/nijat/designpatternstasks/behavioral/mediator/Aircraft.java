package com.nijat.designpatternstasks.behavioral.mediator;

public abstract class Aircraft {
    protected AirTrafficMediator mediator;
    protected String callSign;

    public Aircraft(AirTrafficMediator mediator, String callSign) {
        this.mediator = mediator;
        this.callSign = callSign;
    }

    public abstract void land();
    public abstract void takeoff();

    public void requestLanding()  {
        mediator.requestLanding(this);
    }

    public void requestTakeoff()  {
        mediator.requestTakeoff(this);
    }

    public String getCallSign()   {
        return callSign;
    }
}
