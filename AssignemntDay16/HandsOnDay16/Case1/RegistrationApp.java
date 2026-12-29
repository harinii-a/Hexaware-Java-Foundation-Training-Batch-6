package HandsOnDay16.Case1;

import java.util.Objects;

public class RegistrationApp {

    static class InvalidRegistrationException extends RuntimeException{
        InvalidRegistrationException(String message){
            super(message);
        }
    }

    static void register(String name, String ageText){
        Objects.requireNonNull(name,"name must not be null");

        if(name.isBlank()){
            throw new InvalidRegistrationException("name must not be blank");
        }

        int age=Integer.parseInt(ageText);

        if(age<18 || age> 60){
            throw new InvalidRegistrationException("age must be between 18 and 60 but was " + age);
        }
        System.out.println("registered: "+ name +" (" + age + ")");
    }

    public static void main(String[] args) {
        String[][] registrations = {{"Anita", "22"}, {" ", "25"}, {"Bharath", "abc"}, {null, "30"}, {"Divya", "70"}
        };

        for(String[] registration : registrations){
            try {
                register(registration[0],registration[1]);
            }

            catch(InvalidRegistrationException e){
                System.out.println("invalid: "+e.getMessage());
            }
            catch(NumberFormatException e) {
                System.out.println("age is not a number: " + registration[1]);
            }

            catch(NullPointerException e){
                System.out.println("missing: " + e.getMessage());
            }

            finally {
                System.out.println("--");
            }
        }
    }
}