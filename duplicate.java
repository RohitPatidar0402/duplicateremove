import java.util.*;
class duplicate
{
	public static void main(String ar[])
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter array size");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.println("Enter the array element");
		for(int i=0; i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		HashSet<Integer> set=new HashSet<>();
		for(int x : arr)
		{
			set.add(x);
		}
		System.out.println("Array After Removing Duplicate Element");
		for( int x : set)
		{
			System.out.print(" "+x);
		}
		sc.close();
	}
}