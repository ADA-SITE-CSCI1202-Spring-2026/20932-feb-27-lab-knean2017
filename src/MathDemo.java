public class MathDemo {
   public static void main(String[] args) {
         int a = 5, b = 10;
         int[] numbers = {1, 2, 3, 4, 5};
   
         System.out.println("Min: " + min(a, b));
         System.out.println("Max: " + max(a, b));
         System.out.println("Sum: " + sum(numbers));
         System.out.println("Mean: " + mean(numbers));
         System.out.println("Factorial of 5: " + factorial(5));
      }
   
      public static int min(int a, int b) {
         if (a < b) {
               return a;
         }
         return b;
      }
   
      public static int max(int a, int b) {
         if (a > b) {
               return a;
         }
         return b;
      }
   
      public static int sum(int[] args) {
         int total = 0;
         for (int num : args) {
               total += num;
         }
         return total;
      }
   
      public static float mean(int[] args) {
         return (float) sum(args) / args.length;
      }
   
      public static int factorial(int n) {
         if (n == 0 || n == 1) {
               return 1;
         }
         return n * factorial(n - 1);
   } 
}
// Static methods allow these utilities to be called directly (MathDemo.min(5, 10)) without instantiating an object. 
// It is more memory-efficient while providing easy access to common mathematical operations.