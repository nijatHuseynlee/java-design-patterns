package com.nijat.designpatternstasks.behavioral.mediator;
import java.util.LinkedList;
import java.util.Queue;

public class ControlTower implements AirTrafficMediator {

    private boolean runwayBusy = false;

    private static class Request {
        Aircraft aircraft;
        String type; // "landing" or "takeoff"

        Request(Aircraft aircraft, String type) {
            this.aircraft = aircraft;
            this.type = type;
        }
    }

    private Queue<Request> queue = new LinkedList<>();

    public ControlTower() {
        System.out.println("[TOWER] Runway is clear.\n");
    }

    @Override
    public void requestLanding(Aircraft aircraft) {
        System.out.println("[TOWER] " + aircraft.getCallSign() + " requesting landing.");

        if (!runwayBusy) {
            runwayBusy = true;
            System.out.println("[TOWER] Runway cleared for " + aircraft.getCallSign() + ". Proceed to land.");
            aircraft.land();
        } else {
            queue.add(new Request(aircraft, "landing"));
            System.out.println("[TOWER] Runway is busy. " + aircraft.getCallSign()
                    + " added to queue. Position: " + queue.size());
        }
    }

    @Override
    public void requestTakeoff(Aircraft aircraft) {
        System.out.println("[TOWER] " + aircraft.getCallSign() + " requesting takeoff.");

        if (!runwayBusy) {
            runwayBusy = true;
            System.out.println("[TOWER] Runway cleared for " + aircraft.getCallSign() + ". Proceed to take off.");
            aircraft.takeoff();
        } else {
            queue.add(new Request(aircraft, "takeoff"));
            System.out.println("[TOWER] Runway is busy. " + aircraft.getCallSign()
                    + " added to queue. Position: " + queue.size());
        }
    }

    @Override
    public void notify(Aircraft aircraft, String event) {
        if ("landed".equals(event)) {
            System.out.println("[TOWER] " + aircraft.getCallSign() + " has landed. Runway is now free.");
        } else if ("departed".equals(event)) {
            System.out.println("[TOWER] " + aircraft.getCallSign() + " has departed. Runway is now free.");
        }

        runwayBusy = false;
        processQueue();
    }

    private void processQueue() {
        if (queue.isEmpty()) return;

        Request next = queue.poll();
        runwayBusy = true;

        if ("landing".equals(next.type)) {
            System.out.println("[TOWER] Runway cleared for " + next.aircraft.getCallSign()
                    + " (from queue). Proceed to land.");
            next.aircraft.land();
        } else {
            System.out.println("[TOWER] Runway cleared for " + next.aircraft.getCallSign()
                    + " (from queue). Proceed to take off.");
            next.aircraft.takeoff();
        }
    }
}
