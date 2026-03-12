package Arrays;

// reverse of array
import java.util.Scanner;

public class p4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in=new Scanner(System.in);
		int n=in.nextInt();
		int a[]=new int[n];
		for(int i=0; i<n; i++) {
			a[i]=in.nextInt();
		}
		for(int i=n-1; i>=0; i--) {
			System.out.print(a[i]+" ");
		}

	}

}
