package insuranceband;

import java.util.Scanner;

public class InsurancePremiumBands {
    public static void main(String args[]){
        Scanner sc =  new Scanner(System.in);
        System.out.println("BMI calculator");

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        System.out.print("Enter weight(kg): ");
        double weight = sc.nextDouble();

        System.out.print("Enter height(m): ");
        double height = sc.nextDouble();

        double bmi = weight/(height * height);
        System.out.println("BMI: " + bmi);

        String classification;
        double loading;

        if(bmi < 18.5){
            classification= "Underweight";
            loading = 10;
        }
        else if(bmi < 25){
            classification = "Normal";
            loading = 0;
        }
        else if(bmi< 30) {
            classification = "Overweight";
            loading = 10;
        }
        else{
            classification = "Obese";
            loading = 20;
        }
        System.out.println("BMI classification: " + classification);
        System.out.println("BMI loading: " + loading + "%");

        System.out.println();

        System.out.println("base premium by age band and term");
        System.out.print("Enter policy term (10/20): ");
        int term = sc.nextInt();

        int base= switch(Integer.valueOf(age)){

            case Integer a when a>= 18 && a<= 29 && term == 10 -> 5000;

            case Integer a when a >= 18 && a<= 29 && term == 20 -> 8000;

            case Integer a when a >=30 && a <=44 && term == 10 -> 7000;

            case Integer a when a >=30 && a <= 44 && term == 20 -> 11000;

            case Integer a when a >= 45 && a<= 59 && term == 10 -> 10000;

            case Integer a when a >= 45 && a <=59 && term == 20 ->16000;

            case Integer a when a>= 60 && a<= 65 && term == 10 -> 14000;

            case Integer a when a >= 60 && a<= 65 && term == 20 -> 22000;

            default -> 0;
        };

        System.out.println("Base Premium: Rs."+ base);

        System.out.println();

        System.out.println("final premium calculation");
        System.out.print("Are you a smoker?yes/no: ");
        String smoker = sc.next();

    // assign imp value 20 to smoker
        double smokerValue = 0;
        if (smoker.equalsIgnoreCase("yes")) {
            smokerValue = 20;
        }

        double total = loading + smokerValue;
        double finalPremium = base + total;

        // Comparison and logical operators

        boolean eligible = (age>=18 && age<=60) && (base> 0);

        System.out.println("Smoker Loading: " + smokerValue + "%");
        System.out.println("Total Loading: " + total + "%");

        if(eligible) {
            System.out.println("Eligible - Final Premium: Rs." + finalPremium);
        }
        else {
            System.out.println("NPT ELIGIBLE - Final Premium: Not Available");
        }

System.out.println();

        System.out.println("Process a list of eight applicants in an enhanced for loop");

        String[] names = {"Arun", "Priya", "Kavin", "Divya", "Ravi", "Meena", "Rahul", "Anu"};
        int[] ages = {25,35,48,22, 62, 40,28, 55};

        boolean batchValid = true;

        for (int i=0; i< 8; i++) {
            System.out.println("\nApplicant: " + names[i]);
            if (ages[i] < 18 || ages[i] > 65) {
                System.out.println("Stoped validation");
                batchValid = false;
                break;
            }

            System.out.println("Age: " + ages[i]);
            System.out.println("Applicant Eligible");
        }

        if (batchValid) {
            System.out.println("\nAll applicants passed age validation");
        }

// task 5
//  Primitive local variables and object references are stored in the stack, while objects and arrays are stored in the heap.
//  When objects are no longer reachable, they become eligible for garbage collection, which automatically frees their memory.


    }
}
