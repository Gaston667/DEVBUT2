import java.util.*;

public class Traces {
    public static void main(String[] args) {
        Map<Thread,StackTraceElement[]> map =  Thread.getAllStackTraces();

        for (Map.Entry<Thread, StackTraceElement[]> token : map.entrySet()) {
            Thread thread = token.getKey();
            StackTraceElement[] pileAppel = token.getValue();

            System.out.println(thread.getName() + " :");
            for (StackTraceElement e : pileAppel) {
                System.out.println("  " + e);
            }
            System.out.println(); 
        }
    }
}
