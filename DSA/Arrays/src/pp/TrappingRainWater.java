package pp;
import java.util.*;
public class TrappingRainWater {
	public static int TrapWater(int h[]) {
		int n=h.length;
		int left[]=new int[n];
		left[0]=h[0];
		for(int i=1;i<n;i++) {
			left[i]=Math.max(left[i-1],h[i]);
		}
		int right[]=new int[n],waterlevel=0,trapwater=0;
		right[n-1]=h[n-1];
		for(int i=n-2;i>=0;i--) {
			right[i]=Math.max(right[i+1], h[i]);
		}
		
		for(int i=0;i<n;i++) {
			waterlevel=Math.min(left[i],right[i]);
			trapwater+=waterlevel-h[i];
		}
		return trapwater;
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int hi[]= {4,2,0,3,2,5};
		int ans=TrapWater(hi);
		System.out.print(ans);
	}

}
