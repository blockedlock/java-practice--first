package com.company;
import com.company.enums.DemandStatus;
import com.company.enums.HackStatus;
import com.company.enums.JailStatus;

import java.util.Random;
import java.util.Scanner;



public class PentagonHacker {
    private static HackStatus hackStatus = HackStatus.NOT_STARTED;
    private static JailStatus jailStatus = JailStatus.FREE;
    private static DemandStatus demandStatus = DemandStatus.NEVER;
    private static int myBalance = 0;
    private static final int HACK_CHANCE = 3;
    private static final int DEMAND_CHANCE = 5;

    static Random random = new Random();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) throws InterruptedException {
        runGame();
    }

    public static void runGame() throws InterruptedException {
        boolean running = true;

        System.out.println("You trying to hack pentagon");

        while (running) {
            if (jailStatus == JailStatus.IM_IN_JAIL) {
                System.out.println("you're caught");
                break;
            }

            System.out.println("\nChose the option");
            System.out.println("1.info u already have");
            System.out.println("2.hack");
            System.out.println("3.demand");
            System.out.println("4.ur balance");
            System.out.println("5.give up");


            int caseNumber = scanner.nextInt();

            switch (caseNumber) {
                case 1:
                    showInfo();
                    break;
                case 2:
                    hackIt();
                    break;
                case 3:
                    demand();
                    break;
                case 4:
                    balance();
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("\nwrong");
                    System.out.println("\n");
            }
        }
    }


    public static void showInfo() {
        if (hackStatus == HackStatus.SUCCESS) {
            String symbols = "abcdefghijklmnopqrstuvwxyz" + "ABCDEFGHIJKLMNOPQRSTUVWXYZ" + "0123456789" + "-_?!@^";
            System.out.println(hackStatus.getDescription());

            for (int i = 0; i <= 5; i++) {
                int length = random.nextInt(5, 8);
                StringBuilder info = new StringBuilder();

                for (int a = 0; a < length; a++) {
                    int index = random.nextInt(symbols.length());
                    info.append(symbols.charAt(index));
                }

                System.out.println(info);


            }
        } else {
            System.out.println("\nu have no info");
        }
    }

    public static void hackIt() throws InterruptedException {

        if (hackStatus == HackStatus.SUCCESS) {
            System.out.println("\nu already hacked");
            Thread.sleep(1000);
            return; //exit cause this is done
        }

        if (hackStatus == HackStatus.NOT_STARTED) {
            System.out.println("\ndo u wanna try to hack?");
        } else if (hackStatus == HackStatus.TRIED_BEFORE) {
            System.out.println("\nu wanna try to hack again?");
        }

        System.out.println("1.Yes");
        System.out.println("2.No");

        int selected = scanner.nextInt();

        if (selected == 1) {
            System.out.println("\nProcessing");
            Thread.sleep(1500);
            for (int i = 3; i > 0; i--) {
                System.out.println(i + " seconds left");
                Thread.sleep(1000);
            }

            int rWeHacked = random.nextInt(HACK_CHANCE);

            if (rWeHacked == 1) {
                System.out.println("\nSuccess");
                Thread.sleep(1300);
                hackStatus = HackStatus.SUCCESS;
            } else {
                System.out.println("\nfailure");
                hackStatus = HackStatus.TRIED_BEFORE;
            }

        } else {
            System.out.println("wrong");
            System.out.println("\n");
        }
    }
    public static void demand() throws InterruptedException {

        if (hackStatus != HackStatus.SUCCESS) {
            System.out.println("\nnah bro u don't have info");
            return; //after return code don't run if hackStatus != SUCCESS
        }

        if (demandStatus == DemandStatus.NEVER) {
            System.out.println("\nu wanna Demand a ransom?");
        } else if (demandStatus == DemandStatus.FAILED_ONCE || demandStatus == DemandStatus.FAILED_TWICE) {
            System.out.println("\nu wanna Demand a ransom again?");
        }
        
        System.out.println("1.Yes");
        System.out.println("2.No");
        System.out.println("\n");

        int selected = scanner.nextInt();

        switch (selected) {
            case 1:
                processDemand();
                break;
            case 2:
                break;
            default:
                System.out.println("wrong");
        }
    }

    public static void processDemand() throws InterruptedException {
        System.out.println("\nProcessing");
        System.out.println("\n");
        Thread.sleep(1500);
        for (int i = 3; i > 0; i--) {
            System.out.println(i + " seconds left");
            Thread.sleep(1000);
        }

        int willTheyPay = random.nextInt(DEMAND_CHANCE);

        if (willTheyPay == 1) {
            System.out.println("\nThey paid!");
            Thread.sleep(1300);
            myBalance += 1000000;
            demandStatus = DemandStatus.NEVER;
            hackStatus = HackStatus.TRIED_BEFORE;
            return;
        }

        switch (demandStatus) {
            case NEVER:
                System.out.println("\nu failed once");

                demandStatus = DemandStatus.FAILED_ONCE;
                break;

            case FAILED_ONCE:
                System.out.println("\nu failed twice");

                demandStatus = DemandStatus.FAILED_TWICE;
                break;

            case FAILED_TWICE:
                System.out.println("u lose");

                jailStatus = JailStatus.IM_IN_JAIL;
                break;
        }
    }

    public static void balance() {
        System.out.println("\n" + myBalance);
    }
}

