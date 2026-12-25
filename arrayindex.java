class arrayindex 
{
	public static void main(String[] args) 
	{
		int arr[] = {1,12,42,54,87,54,76,67};
		for(int i = 0;i<arr.length;i=i+1){
		if( i%2==0 && arr[i]>=10 && arr[i]<=99 && arr[i]%2==0){
			System.out.println(arr[i]);
		
		}
	}
	}
}