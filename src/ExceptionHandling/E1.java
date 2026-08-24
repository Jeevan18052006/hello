package ExceptionHandling;

public class E1 {
    static void main(String[] args) {
      int i,j,k=0;
      i=10;
      j=0;
      try{
          k=i/j;
          int[] arr={1,2,3,4,5};
          System.out.println(arr[10]);
      }catch(ArithmeticException e){
          System.out.println("cannot divide by zero");
      }catch(Exception e){
          System.out.println("unknown exception");
      }finally {
          System.out.println("this will execute no matter what");

      }
        System.out.println("hello");
   }static {
        System.out.println("execution Starts");
    }

}
