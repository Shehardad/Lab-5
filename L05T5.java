import java.util.Scanner;
public class L05T5 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
final int X = 0;
int n;
System.out.print("Enter the numbers in a sequence: ");
n = sc.nextInt();
int max = n;
 while(n != X){
n = sc.nextInt();
  if(n > max)
  {
    max = n;
  }
  
}
System.out.print("The largest element of  the sequence is " + max);
}
}