package Arrays;

//second smallest and second largest in array 
import java.util.Scanner;

public class p3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in=new Scanner(System.in);
		int n=in.nextInt();
		int a[]=new int[n];
		for(int i=0; i<n; i++) {
			a[i]=in.nextInt();
		}
		int smallest=Integer.MAX_VALUE;
		int secondSmallest=Integer.MAX_VALUE;
		int largest=Integer.MIN_VALUE;
		int secondLargest=Integer.MIN_VALUE;
		for(int i=0; i<n; i++) {
			if(a[i]<smallest) {
				secondSmallest=smallest;
				smallest=a[i];
			}
			else if(a[i]<secondSmallest && a[i]!=smallest) {
				secondSmallest=a[i];
			}
			if(a[i]>largest) {
				secondLargest=largest;
				largest=a[i];
			}
			else if(a[i]>secondLargest&& a[i]!=largest) {
				secondLargest=a[i];
			}
		}
	System.out.println("seccondsmallest: "+secondSmallest);
	System.out.println("secondlargest: "+secondLargest);
	}
}
