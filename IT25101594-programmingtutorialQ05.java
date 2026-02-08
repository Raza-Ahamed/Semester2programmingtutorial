class Calculator {
   int add(int a, int b) {
       return a + b;
   }
 
   int multiply(int a, int b) {
       return a * b;
   }
 
   int square(int a) {
       return a * a;
   }
}
 
public class IT25101594 {
   public static void main(String[] args) {
       Calculator cal = new Calculator();
 
       int result1 = cal.square(cal.add(cal.multiply(3, 4), cal.multiply(5, 7)));
       int result2 = cal.add(cal.square(cal.add(4, 7)), cal.square(cal.add(8, 3)));
   }
}
