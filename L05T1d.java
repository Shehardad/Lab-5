import java.util.Scanner;
public class L05T1d {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter N: ");
int N = sc.nextInt();
int sum = 0;
int i = 1;
while  (i <= N) {
sum = sum + (i * i * i);
i++;
}
System.out.println("Sum of cubes = " + sum);
}
}