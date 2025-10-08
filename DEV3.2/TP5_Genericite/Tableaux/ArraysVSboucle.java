import java.util.Arrays;

public class ArraysVSboucle {
    public static void main(String[] args) {
        Arrays.sort(args, String.CASE_INSENSITIVE_ORDER);
        if (args.length <= 5) {
            System.out.println(Arrays.toString(args));
        }else{
            System.out.println(Arrays.toString(Arrays.copyOf(args, 5)));
        }
        
    }
}
