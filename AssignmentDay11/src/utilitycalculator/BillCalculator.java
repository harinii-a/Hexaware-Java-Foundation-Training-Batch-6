package utilitycalculator;

import java.util.Scanner;

public class BillCalculator {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Calculate the bill for consumption");
        System.out.print("Enter consumption amt: ");
        int units = sc.nextInt();
        int res = 0;

        if (units < 0) {
            System.out.println("Invalid consumption");
            return;
        } else if (units <=100) {
            res = units * 2;
        } else if (units<= 200) {
            res = (100 * 2) + (units-100)*3;
        } else if (units <= 400) {
            res = (100*2) + (100 * 3)+ (units-200)* 5;
        } else {
            res = (100 * 2) + (100*3) + (200*5) + (units-400)*7;
        }

        System.out.println("Bill Rs." + res);
        System.out.println();

        System.out.print("Enter consumer category: ");
        String category = sc.next();

        int charge = switch(category.toLowerCase()) {
            case "domestic" -> 50;
            case "commercial" -> 150;
            case "industrial" -> 300;
            default -> 0;
        };

        System.out.println("Fixed Charge: Rs." + charge);
        System.out.println();


        System.out.println("bill amount after surcharge and rebate");
        // surcharge means we should pay additionally
        // rebate means its discount
        // late payment - 5% additional charge
        // online payment - 2% discount

        System.out.print("Enter bill amount: ");
        double billAmount = sc.nextDouble();
        double surcharge = 0.0;
        double rebate = 0.0;

        System.out.print("Is payment late? yes or no: ");
        String late = sc.next();


        System.out.print("Is payment online? yes or no: ");
        String online = sc.next();

        if (late.equalsIgnoreCase("yes")) {
            surcharge = billAmount * 5/100;
        }
        if (online.equalsIgnoreCase("yes")) {
            rebate = billAmount * 2/100;
        }
// multiplication and division are performed before addition and subtraction
        double finalBill = billAmount + surcharge - rebate;
        System.out.println("Final bill is : Rs."+finalBill);

        System.out.println();
        System.out.println("12 month statement using for loop");

        int[] unitsReading = {100,120,150,180,200,220,250, 270,300, 320,350, 400};

        for(int i=0; i<12; i++){
            double bill;
            if (unitsReading[i] <= 100) {
                bill = unitsReading[i] * 2;
            }
            else if (unitsReading[i] <= 200) {
                bill = 100*2 + (unitsReading[i]-100) * 3;
            }
            else if (unitsReading[i] <= 400) {
                bill = 100* 2 + 100 * 3+ (unitsReading[i] - 200) * 5;
            }
            else {
                bill = 100*2 + 100*3 + 200*5 + (unitsReading[i] - 400) * 7;
            }
            System.out.println("Month " + (i + 1)+"\nUnits: " + unitsReading[i]+ "\nBill: Rs." + bill+"\n");
        }

        System.out.println();
        System.out.println("meter readings using do while loop");

        int reading;
        do{
            System.out.print("Enter meter reading press 0 to stop: ");
            reading = sc.nextInt();
            if (reading!= 0) {
                System.out.println("Meter Reading: " +reading);
            }
        } while(reading != 0);

        System.out.println("Reading stopped");


        System.out.println("primitive casting issues");

        System.out.println("int division");
        int a = 10;
        int b = 3;
        System.out.println("Result: "+a/b);
        // issue: decimal part is lost cuz both are integers
        // solve : cast to double
        System.out.println("After resolved, Result: "+(double)a/b);

        System.out.println("int overflow");
        int c = 2147483647;
        int result = c + 1;
        System.out.println(result);

        // gives negative value due to overflow
        // solve : use long

        long d = 2147483647L;
        long resultd = d + 1;
        System.out.println(resultd);

        System.out.println("double to int");
        double amount = 125.75;
        int result3 = (int)amount;
        System.out.println(result3);

        //decimal part is lost
        // solve round to nearest

        int result4 = (int) Math.round(amount);
        System.out.println(result4);


    }
}
