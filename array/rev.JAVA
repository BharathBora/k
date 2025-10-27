
import java.util.Scanner;
public class rev {
	public static boolean isPalind(int x[]);
	{
		int temp=x[i];
		int r=0;
		while(x[i]>0)
		{
			r=x[i]%10+r*10;
			x[i]=x[i]/10;
		}
		if(temp==x[i])
			return true;
		else
			return false;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n,x[],i,count=0;
		n=sc.nextInt();
		x=new int[n];
		for(i=0;i<n;i++)
		{
			x[i]=sc.nextInt();
		}
		for(i=0;i<n;i++)
		{
		if(isPalind(i))
		count++;
		}
		System.out.println(count);
	}
}
