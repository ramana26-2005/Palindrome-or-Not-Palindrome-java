import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int org = n;
		int resv =0;
		while(n>0){
		    resv =(resv*10) + n%10;
		    n=n/10;
		
		}
		if(org==resv){
		    System.out.println("Palindrome");
		}
		else{
		    System.out.println("Not Palindrome");
		}
		
	}
}