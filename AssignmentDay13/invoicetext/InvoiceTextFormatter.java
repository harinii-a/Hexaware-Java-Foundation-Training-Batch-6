package AssignmentDay13.invoicetext;


import java.util.*;

class InvoiceLine{
    String name;
    int quantity;
    double price;

    InvoiceLine(String name,int quantity,double price){
        this.name=name;
        this.quantity=quantity;
        this.price=price;
    }

    public String toString(){
        return String.format("%-15s %5d ₹%10.2f",name,quantity,price);
    }
}

class Invoice{
    static int counter;
    static{
        counter=1000;
    }

    final double taxRate=18;
    int invoiceNo;
    List<InvoiceLine> items=new ArrayList<>();

    Invoice(){
        invoiceNo=++counter;
    }

    double total(){
        double sum=0;
        for(InvoiceLine i:items)
            sum+=i.quantity*i.price;
        return sum;
    }

    public String toString(){
        return "Invoice No: "+invoiceNo+" Total: ₹"+total();
    }
}

class RetailInvoice extends Invoice{}
class CorporateInvoice extends Invoice{}

public class InvoiceTextFormatter{
    public static void main(String[] args) {

        String s = "";
        long t = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            s += "Item " + i + "\n";
        }
        long t1 = System.nanoTime() - t;

        StringBuilder sb = new StringBuilder();
        t = System.nanoTime();
        for (int i = 0; i < 1000; i++) sb.append("Item ").append(i).append("\n");
        long t2 = System.nanoTime() - t;

        StringBuffer sf = new StringBuffer();
        t = System.nanoTime();
        for (int i = 0; i < 1000; i++) sf.append("Item ").append(i).append("\n");
        long t3 = System.nanoTime() - t;

        System.out.println("String: " + t1);
        System.out.println("StringBuilder: " + t2);

        System.out.println("StringBuffer: " + t3);

    }

}
