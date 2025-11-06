package appels.src;


public class factoriel {

   public static int facDen(int n, int i){
      String indent = "\t".repeat(i);
      int indentation = i;
      int res = 0;
      System.out.println(indent+"Appel de facDen("+n+")");
      if (n == 0 || n == 1) {
         //Thread.dumpStack();// affiche toute le pile d'appelle recursif
         System.out.println(indent+"facDen("+n+") revoie "+1);
         return 1;
      }else if (n == 2 ){
         //Thread.dumpStack()
         System.out.println(indent+"facDen("+n+") revoie "+2);
         return 2;
      }else{
         res = n * facDen(n-1, indentation+1);
      }
      System.out.println(indent +"facDen("+n+") revoie "+res);
      return res;
   }

   public static void main(String[] args) {
      if (args.length < 1) {
         System.out.println("make <arg>");
      }else{
         int n = Integer.parseInt(args[0]);
         System.out.println("\n"+n+"! = "+facDen(n, 0));
      }
      
   }
}
