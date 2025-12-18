package stringManipulations.stringTokenization;
import java.util.StringTokenizer;

public class Test1 {

	

	public static void main(String[] args) {
		
		//default delimiter
		System.out.println("dafault delimeter  :");
		System.out.println("-------------------------------------");
		String str1="enjam loshan reddy";
		StringTokenizer stn1=new StringTokenizer(str1); 
		int counttokens=stn1.countTokens();
		System.out.println("The given string : "+str1);
		System.out.println("No of tokens : "+counttokens);
		System.out.println("list of tokens : ");
		while(stn1.hasMoreTokens()) {
			System.out.println("\t\t\t"+stn1.nextToken());
		}
		
		System.out.println();
		
		System.out.println("explicit delimeter  :");
		System.out.println("--------------------------------------");
		String str2="enjam-loshan-reddy";
		StringTokenizer stn2=new StringTokenizer(str2,"-"); 
		int counttokens1=stn2.countTokens();
		System.out.println("The given string : "+str2);
		System.out.println("No of tokens : "+counttokens1);
		System.out.println("list of tokens : ");
		while(stn2.hasMoreTokens()) {
			System.out.println("\t\t\t"+stn2.nextToken());
		}
		
		
		
		
	}

}
