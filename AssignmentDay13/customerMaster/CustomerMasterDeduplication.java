package AssignmentDay13.customerMaster;

import java.util.*;

class Customer{
    private String email;

    Customer(String email){
        this.email=email.trim().toLowerCase();
    }

    @Override
    public boolean equals(Object obj){
        if(this==obj) return true;
        if(!(obj instanceof Customer)) return false;
        Customer c=(Customer)obj;
        return email.equals(c.email);
    }

    @Override
    public int hashCode(){
        return Objects.hash(email);
    }

    @Override
    public String toString(){
        return email;
    }
}

record CustomerRecord(String email){
    CustomerRecord{
        email=email.trim().toLowerCase();
    }
}

interface Notifier{
    void send(String message);

    default void status(){
        System.out.println("Notification sent");
    }

    static boolean validEmail(String email){
        return email.contains("@");
    }
}

class EmailNotifier implements Notifier{
    public void send(String message){
        System.out.println("Email: "+message);
    }
}

class SmsNotifier implements Notifier{
    public void send(String message){
        System.out.println("SMS: "+message);
    }
}

interface Verified{}

class VerifiedCustomer implements Verified{}

@FunctionalInterface
interface MessageFormatter{
    String format(String message);
}

public class CustomerMasterDeduplication{
    public static void main(String[] args){

        HashSet<Customer> customers=new HashSet<>();
        customers.add(new Customer(" Arun@gmail.com "));
        customers.add(new Customer("arun@gmail.com"));
        customers.add(new Customer("Priya@gmail.com"));

        CustomerRecord c1=new CustomerRecord(" Arun@gmail.com ");
        CustomerRecord c2=new CustomerRecord("arun@gmail.com");
        System.out.println(c1.equals(c2));
        System.out.println(c1.hashCode()==c2.hashCode());

        String name=" Arun Kumar ";
        String clean=name.trim();
        String normal=clean.toLowerCase();
        String[] parts=clean.split(" ");


        System.out.println(normal);



        String s1="Java";
        String s2="Java";
        String s3=new String("Java");

        System.out.println(s1==s2);
        System.out.println(s1==s3);
        System.out.println(s1.equals(s3));

        EmailNotifier email=new EmailNotifier();
        email.send("Welcome");
        email.status();
        System.out.println(Notifier.validEmail("abc@gmail.com"));
    }
}
