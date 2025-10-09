package Récursivité.Appels;

public class factoriel {

   public static int facDen(int n){
      if (n == 0 || n == 1) {
         return 1;
      }else if (n == 2 ){
         return 2;
      }else{
         return n * facDen(n-1);
      }
   }

   public static void main(String[] args) {
      if (args.length < 1) {

         System.out.println(" il faut le n");
         
      }else{
         int n = Integer.parseInt(args[0]);
         System.out.println(n+"! = "+facDen(n));
      }
      
   }
}
