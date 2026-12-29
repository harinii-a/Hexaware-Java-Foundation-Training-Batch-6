package HandsOnDay16.Case3;

public class MarksApp {
    static class InvalidMarkException extends RuntimeException{
        InvalidMarkException(String message, Throwable cause){
            super(message, cause);
        }
    }

    static class ReportSession implements AutoCloseable{
        String title;

        ReportSession(String title){
            this.title = title;
            System.out.println("-- open " + title);
        }

        void line(String text){
            System.out.println("   " + text);
        }
        @Override
        public void close() {
            System.out.println("-- close " + title);
        }
    }

    static int parseMark(String text){
        try {
            return Integer.parseInt(text.trim());
        }
        catch (NumberFormatException e){
            throw new InvalidMarkException("mark is not a number: "+text,e);
        }
    }
    public static void main(String[] args) {
        String[] marks = {"88", " 74 ", "7o", "60"};

        try (ReportSession report = new ReportSession("Marks report")){
            for (String m : marks) {
                report.line("mark = "+parseMark(m));
            }
        }
        catch(InvalidMarkException e){
            System.out.println("stopped: "+e.getMessage());
            System.out.println("cause: "+e.getCause());
        }
    }
}
