import java.util.Scanner;

class Array2DInverse{
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int[][] a = new int[2][2];

System.out.println("Enter 4 elements:");
for (int i = 0; i < 2; i++) {
for (int j = 0; j < 2; j++) {
a[i][j] = sc.nextInt();
}
}

int d = a[0][0] * a[1][1] -
a[0][1] * a[1][0];

if (d == 0) {
System.out.println("Inverse not possible");
} else {
System.out.println("Inverse is:");
System.out.println((double)a[1][1]/d + " " +
(double)-a[0][1]/d);
System.out.println((double)-a[1][0]/d + " " +
(double)a[0][0]/d);
}
}
}
