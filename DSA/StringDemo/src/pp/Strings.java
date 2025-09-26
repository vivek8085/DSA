package pp;
import java.util.*;
public class Strings {

	static boolean palin(String s) {
		for(int i=0;i<s.length()/2;i++) {
			 int n=s.length();
			 if(s.charAt(i)!=s.charAt(n-1-i)) {
				 return false;
			 }
		}
		return true;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.print(palin("racecr"));
		
	}

}
