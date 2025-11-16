import java.util.Scanner;
public class L05T2 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter a number to get its factorial: ");
int n = sc.nextInt();
int f = n;
int i = 1;
while (i < n)
  {
    f = f * i;
    i++;
  }
System.out.print("Factorial of " + n + " is: " + f);
}
}
