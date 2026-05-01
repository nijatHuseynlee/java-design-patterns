package com.nijat.designpatternstasks.behavioral.mediator;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("=== Airport Traffic Control System ===\n");

        ControlTower tower = new ControlTower();

        Aircraft flight1 = new CommercialFlight(tower, "TK-101");
        Aircraft jet = new PrivateJet(tower, "G-JETS");
        Aircraft cargo = new CargoPlane(tower, "CARGO-1");
        Aircraft flight2 = new CommercialFlight(tower, "TK-202");

        // Normal flow
        flight1.requestLanding();
        jet.requestLanding();
        flight1.requestTakeoff();

        System.out.println("\n--- Busy runway scenario ---\n");

        cargo.requestLanding();
        flight2.requestLanding();
        jet.requestTakeoff();
    }
}
