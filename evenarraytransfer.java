class evenarraytransfer 
{
	public static void main(String[] args) 
	{
		int arr1[] = {10,20,33,44,87,67};
		int arr2[] = new int[arr1.length];
		int j = 0;
		for (int i=0;i<arr1.length ;i=i+1 )
		{
			if(arr1[i]%2==0){
			  arr2[j]=arr1[i];
			  j=j+1;
				  }
		}
		for(int i=0;i<j;i=i+1){
			System.out.println(arr2[i]);
		    }
		
	}
}
