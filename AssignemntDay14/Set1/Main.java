package AssignemntDay14.Set1;


import java.util.*;
import java.time.*;

public class Main {
    public static void main(String[] args) {

        List<Ticket> tickets = new ArrayList<>();

        tickets.add(new Ticket(101,"Arun","Login issue","Technical",3,LocalDateTime.of(2026,1,1,9,0),false));
        tickets.add(new Ticket(102,"Bala","Payment failed","Billing",5,LocalDateTime.of(2026,1,1,9,30),true));
        tickets.add(new Ticket(103,"Charu","Slow website","Technical",2,LocalDateTime.of(2026,1,1,10,0),false));
        tickets.add(new Ticket(104,"Arun","Login issue","Technical",4,LocalDateTime.of(2026,1,2,9,0),false));
        tickets.add(new Ticket(105,"Divya","Refund request","Billing",4,LocalDateTime.of(2026,1,2,10,0),true));
        tickets.add(new Ticket(106,"Bala","Account locked","Account",5,LocalDateTime.of(2026,1,2,11,0),false));
        tickets.add(new Ticket(107,"Ezhil","Password reset","Account",2,LocalDateTime.of(2026,1,3,9,0),false));
        tickets.add(new Ticket(108,"Farah","Network issue","Technical",3,LocalDateTime.of(2026,1,3,10,0),true));
        tickets.add(new Ticket(109,"Bala","Payment failed","Billing",3,LocalDateTime.of(2026,1,3,11,0),false));
        tickets.add(new Ticket(110,"Gokul","App crash","Technical",5,LocalDateTime.of(2026,1,4,9,0),false));

        //remove duplicates using LinkedHashSet
        tickets.sort(Comparator.comparing(t -> t.createdAt));
        LinkedHashSet<Ticket> unique = new LinkedHashSet<>(tickets);

        System.out.println("UNIQUE TICKETS");
        unique.forEach(System.out::println);

        //sort using Comparator

        Comparator<Ticket> comp = Comparator.comparingInt((Ticket t) -> t.priority).reversed()
                .thenComparing(t -> t.createdAt).thenComparingInt(t -> t.ticketNo);

        List<Ticket> sorted = new ArrayList<>(unique);
        sorted.sort(comp);
        System.out.println("\nSORTED TICKETS");
        sorted.forEach(System.out::println);

        //Priority queue

        PriorityQueue<Ticket> queue = new PriorityQueue<>(comp);
        queue.addAll(unique);
        System.out.println("\nPRIORITY QUEUE");
        while (!queue.isEmpty()) {
            System.out.println("Serving: " + queue.poll());
        }

        // HashMap and TreeMap reports

        HashMap<String, Integer> categoryCount = new HashMap<>();
        TreeMap<String, Integer> userCount = new TreeMap<>();

        for (Ticket t : unique) {
            categoryCount.put(t.category,categoryCount.getOrDefault(t.category, 0) + 1);
            userCount.put(t.user,userCount.getOrDefault(t.user, 0) + 1);
        }

        System.out.println("\nTICKETS PER CATEGORY (HashMap)");
        System.out.println(categoryCount);

        System.out.println("\nTICKETS PER USER (TreeMap)");
        System.out.println(userCount);

        //remove resolved tickets using Iterator

        Iterator<Ticket> it = sorted.iterator();

        while (it.hasNext()) {
            Ticket t = it.next();
            if (t.resolved) {
                it.remove();
            }
        }

        System.out.println("\nUNRESOLVED TICKETS");
        sorted.forEach(System.out::println);
    }
}
