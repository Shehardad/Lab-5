import java.util.Scanner;
public class L05T1b {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter a number: ");
int a = sc.nextInt();
System.out.print("Enter another number: ");
int b = sc.nextInt();
if (a <= b) {
while (a <= b) {
System.out.print(a + " ");
a++;
}
}
else {
while (a >= b) {
System.out.print(a + " ");
a--;
}
}
}
}
