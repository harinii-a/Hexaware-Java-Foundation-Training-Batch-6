package AssignemntDay14.Set1;


import java.time.LocalDateTime;
import java.util.Objects;

public class Ticket {
    int ticketNo;
    String user;
    String summary;
    String category;
    int priority;
    LocalDateTime createdAt;
    boolean resolved;

    public Ticket(int ticketNo, String user, String summary, String category, int priority, LocalDateTime createdAt, boolean resolved) {
        this.ticketNo = ticketNo;
        this.user = user;
        this.summary = summary;
        this.category = category;
        this.priority = priority;
        this.createdAt = createdAt;
        this.resolved = resolved;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Ticket)) return false;

        Ticket t = (Ticket) obj;
        return user.equals(t.user) && summary.equals(t.summary);
    }

    @Override
    public int hashCode() {
        return Objects.hash(user, summary);
    }

    @Override
    public String toString() {
        return ticketNo +" "+user +" " + summary+ " "+ category+" P:" + priority + " " + createdAt;
    }
}
