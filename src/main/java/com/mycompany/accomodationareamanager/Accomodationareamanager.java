/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.accomodationareamanager;

/**
 *
 * @author mmuka
 */

import java.util.Scanner;

abstract class AccommodationArea {
    protected String name;
    protected int occupants;
    protected boolean[] lights = new boolean[3]; // lights 1–3

    public AccommodationArea(String name) {
        this.name = name;
        this.occupants = 0;
        for (int i = 0; i < 3; i++) lights[i] = false;
    }

    public void addOccupants(int n) {
        occupants += n;
    }

    public void removeOccupants(int n) {
        occupants = Math.max(0, occupants - n);
    }

    public boolean switchLightOn(int lightNum) {
        if (lightNum >= 1 && lightNum <= 3) {
            lights[lightNum - 1] = true;
            return true;
        }
        return false;
    }

    public boolean switchLightOff(int lightNum) {
        if (lightNum >= 1 && lightNum <= 3) {
            lights[lightNum - 1] = false;
            return true;
        }
        return false;
    }

    public void reportStatus() {
        System.out.println("Area: " + name);
        System.out.println("Occupants: " + occupants);
        System.out.print("Lights: ");
        for (int i = 0; i < 3; i++) {
            System.out.print("[" + (i + 1) + ": " + (lights[i] ? "ON" : "OFF") + "] ");
        }
        System.out.println();
    }
}

class GymArea extends AccommodationArea {
    public GymArea() {
        super("Gym");
    }
}

class SwimmingArea extends AccommodationArea {
    public SwimmingArea() {
        super("Swimming Pool");
    }
}

public class EstatesManagerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AccommodationArea gym = new GymArea();
        AccommodationArea pool = new SwimmingArea();
        AccommodationArea activeArea = gym;

        boolean running = true;

        while (running) {
            System.out.println("\nMenu:");
            System.out.println("S – Select active area (G = Gym, P = Swimming)");
            System.out.println("W – Add occupants");
            System.out.println("X – Remove occupants");
            System.out.println("Y – Switch ON light (1–3)");
            System.out.println("Z – Switch OFF light (1–3)");
            System.out.println("R – Report status");
            System.out.println("Q – Quit");
            System.out.print("Enter command: ");
            String command = scanner.nextLine().trim().toUpperCase();

            switch (command) {
                case "S":
                    System.out.print("Select area (G = Gym, P = Swimming): ");
                    String area = scanner.nextLine().trim().toUpperCase();
                    if (area.equals("G")) {
                        activeArea = gym;
                        System.out.println("Gym selected.");
                    } else if (area.equals("P")) {
                        activeArea = pool;
                        System.out.println("Swimming Pool selected.");
                    } else {
                        System.out.println("Invalid area. Try again.");
                    }
                    break;

                case "W":
                    int add = promptForInt(scanner, "Enter number of occupants to add: ");
                    activeArea.addOccupants(add);
                    System.out.println(add + " occupants added.");
                    break;

                case "X":
                    int remove = promptForInt(scanner, "Enter number of occupants to remove: ");
                    activeArea.removeOccupants(remove);
                    System.out.println(remove + " occupants removed.");
                    break;

                case "Y":
                    int lightOn = promptForLight(scanner, "Enter light number to switch ON (1–3): ");
                    activeArea.switchLightOn(lightOn);
                    System.out.println("Light " + lightOn + " switched ON.");
                    break;

                case "Z":
                    int lightOff = promptForLight(scanner, "Enter light number to switch OFF (1–3): ");
                    activeArea.switchLightOff(lightOff);
                    System.out.println("Light " + lightOff + " switched OFF.");
                    break;

                case "R":
                    activeArea.reportStatus();
                    break;

                case "Q":
                    running = false;
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid command. Try again.");
            }
        }

        scanner.close();
    }

    private static int promptForInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer.");
            }
        }
    }

    private static int promptForLight(Scanner scanner, String message) {
        while (true) {
            int light = promptForInt(scanner, message);
            if (light >= 1 && light <= 3) return light;
            System.out.println("Invalid light number. Must be 1, 2, or 3.");
        }
    }
}

   
       
    
