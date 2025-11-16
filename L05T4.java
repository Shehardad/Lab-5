import java.util.Scanner;
public class L05T4 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int n;
int i = 0;
System.out.print("Input: ");
do
{
  n = sc.nextInt();

  if(n != 0) {
  i++;
  }
} while (n != 0);

System.out.print("Output:" + i);
}
}
