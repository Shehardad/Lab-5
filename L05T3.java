import java.util.Scanner;
public class L05T3 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int i = 1;
int z = 0;
int N = sc.nextInt();
System.out.print("Input: ");
System.out.print(N + "  ");
while (i <= N)
{
int n = sc.nextInt();
System.out.print(n + "  ");
   if (n == 0)
     {
       z++; 
     }
i++;
}
System.out.print("        Output: " + z);
}
}



