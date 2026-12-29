package HandsOnDay16.Case2;

public class WalletApp {
    static class InsufficientFundsException extends Exception{
        InsufficientFundsException(String message){
            super(message);
        }
    }

    static int balance = 500;
    static void withdraw(int amount) throws InsufficientFundsException{
        if(amount<=0){
            throw new InsufficientFundsException("amount must be positive");
        }
        else if(amount>balance){
            throw new InsufficientFundsException("need "+ amount+" but balance is " +balance);
        }
        else {
            balance = balance - amount;
            System.out.println("withdrew "+ amount);
        }

    }

    public static void main(String args[]){
        String[] requests = {"200" , "abc" , "900","100"};

            for (String s : requests) {
                try {
                    withdraw(Integer.parseInt(s));
                }
                catch (InsufficientFundsException e){
                    System.out.println("refused: "+e.getMessage());
                }
                catch (NumberFormatException e){
                    System.out.println("not a number: "+s);
                }
                finally {
                    System.out.println("balance now: "+balance);
                }
            }

            try {
                withdraw(-5);
            }
            catch (InsufficientFundsException | IllegalArgumentException e){
                System.out.println("error "+e.getMessage());
            }


    }
}
