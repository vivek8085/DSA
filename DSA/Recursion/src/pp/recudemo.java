package pp;
import java.util.*;
public class recudemo {
	
	public static void Decrease(int n) {
		if(n==1) {
			System.out.print(1);
			return;
		}
		System.out.print(n+" ");
//		n=n-1;
		Decrease(n-1);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Decrease(10);
	}

}
