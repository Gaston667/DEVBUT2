import java.util.Queue;

public class ConstArbre {
    private Queue[] pileDeNode;
    private int val;
    public ConstArbre(String[] tokens){
        //Je construit mon tab contenant les valeurs 
        for (String token : tokens) {
            // Si c'est un nombre
            try {
                val = Integer.parseInt(token);
                Node node =new Node(val, null, null)
            } catch (NumberFormatException e) {
                
            }
            
           
        }
    }
}
