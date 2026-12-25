import java.util.Scanner;
class demo8{

	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
     System.out.println("Enter the array size:");
		int n = sc.nextInt();
	    int arr[] = new int[n];
	  System.out.println("Enter the array elements");
		for(int i=0;i<n;i++){
		arr[i]= sc.nextInt();
		}
		for(int i=0;i<n;i++){
		System.out.println("the array elements"+arr[i]);	
		}
	}
} 