package AssignmentDay15.Se2;

import java.util.*;
import java.util.function.*;

@FunctionalInterface
interface DiscountRule {
    double apply(double fee);

    default void display(String name) {
        System.out.println(name + " discount applied");
    }
}

class Student {
    String name;
    double fee;

    Student(String name, double fee) {
        this.name = name;
        this.fee = fee;
    }

    String getName() {
        return name;
    }

    double getFee() {
        return fee;
    }

    public String toString() {
        return name + " Fee: " + fee;
    }
}

class FeeUtils {
    static double addTax(double fee) {
        return fee * 1.18;
    }
}

public class Main {
    static Optional<Student> findStudent(List<Student> students, String name) {
        return students.stream()
                .filter(s -> s.name.equals(name))
                .findFirst();
    }
// correct way
    static void printName(String name) {
        System.out.println(name);
    }

    public static void main(String[] args) {

        //Custom DiscountRule

        DiscountRule earlyBird = fee -> fee * 0.90;
        DiscountRule sibling = fee -> fee * 0.95;
        DiscountRule scholarship = fee -> fee * 0.80;

        System.out.println("DISCOUNT RULES");
        System.out.println(earlyBird.apply(10000));
        System.out.println(sibling.apply(10000));
        System.out.println(scholarship.apply(10000));

        earlyBird.display("Early Bird");



        Function<Double, Double> early = fee -> {
            System.out.println("Early bird");
            return fee*0.90;
        };

        Function<Double, Double> sib = fee -> {
            System.out.println("Sibling");
            return fee*0.95;
        };

        Function<Double, Double> scholar = fee -> {
            System.out.println("Scholarship");
            return fee*0.80;
        };

        Function<Double, Double> result = early.andThen(sib).andThen(scholar);

        System.out.println("\nANDTHEN");
        System.out.println("Final Fee: " + result.apply(10000.0));

        Function<Double, Double> result2 = scholar.compose(sib).compose(early);

        System.out.println("\nCOMPOSE");
        System.out.println("Final Fee: " + result2.apply(10000.0));

        //procedural to lambda and method reference

        List<Student> students = new ArrayList<>();

        students.add(new Student("Arun", 10000));
        students.add(new Student("Bala", 15000));
        students.add(new Student("Charu", 12000));

        System.out.println("\nOLD METHOD");

        Function<Double, Double> newMethod = fee->fee * 0.90;

        System.out.println("NEW METHOD");
        System.out.println(newMethod.apply(10000.0));

        System.out.println("\nMETHOD REFERENCE");
        students.forEach(System.out::println);

        // Optional
        System.out.println("\nOPTIONAL");

        findStudent(students, "Arun").map(Student::getName).ifPresent(System.out::println);

        System.out.println(findStudent(students, "Ravi").map(Student::getName).orElse("Student not found")
        );



        //static method reference
        Function<Double, Double> tax = FeeUtils::addTax;

        //bound instance method reference
        Student s = students.get(0);
        Supplier<Double> fee = s::getFee;

        //unbound instance method reference
        Function<Student, String> name = Student::getName;

        //constructor reference
        BiFunction<String, Double, Student> create = Student::new;

        System.out.println("\nMETHOD REFERENCES");
        System.out.println(tax.apply(10000.0));
        System.out.println(fee.get());
        System.out.println(name.apply(s));
        System.out.println(create.apply("Divya", 20000.0));
    }
}
