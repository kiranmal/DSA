import java.util.Scanner;

public class BigNumINA{

public static void main(String[] args){
	System.out.println("Enter the value you want to insert in array");
	Scanner sc= new Scanner(System.in);
	int n=sc.nextInt();
	
	int[] a= new int[n];
	
	System.out.println("Enter "+n+" elements: ");
	for(int i=0;i<n;i++){
		a[i]=sc.nextInt();

		}
	getBigAndSmall(a);
}

public static void getBigAndSmall(int[] a){
	int max=Integer.MIN_VALUE;
	int min=Integer.MAX_VALUE;
	for(int num:a){

	if(num > max)
		max=num;
	if(num < min)
		min=num;

}

System.out.print("Max ->"+max+" Min -> "+min+" and their differnce is"+ (max-min));
}
}