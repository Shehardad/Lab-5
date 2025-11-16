import java.util.Scanner;
public class L05T1c {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter N: ");
int N = sc.nextInt();
int sum = 0;
int i = 0;
while (i < N) {
int number = sc.nextInt();
sum = sum + number;
i++;
}
System.out.println("Sum = " + sum);
}
}

