package pp;
//import java.lang.reflect.Array;
import java.util.*;
public class Pairs {

	public static void pair(int num[]) {
		for(int i=0;i<num.length;i++) {
			for(int j=i;j<num.length;j++) {
				System.out.print("{"+i+","+j+"}");
			}
			System.out.println();
		}
	}
	
	//Brute Force
	public static void subarr(int num[]) {
		int MAX=Integer.MIN_VALUE;
		for(int i=0;i<num.length;i++) {
			int start=i;
			for(int j=i;j<num.length;j++) {
				int end=j;
				int sum=0;
				for(int k=start;k<end;k++) {
					System.out.print(num[k]);
					sum+=num[k];
//					System.out.print("Sum=>"+sum);
					if(MAX<sum) {
						MAX=sum;
					}
				}
				System.out.println();
			}
		}
		System.out.println("MAX sum=> "+MAX);
	}
	
	//Prfix sum approch
	public static void Prefix(int num[]) {
		int MAX=Integer.MIN_VALUE;
		int prefix[]=new int[num.length];
		prefix[0]=num[0];
		for(int i=1;i<prefix.length;i++) {
			prefix[i]=prefix[i-1]+num[i];
		}
		for(int i=0;i<num.length;i++) {
			int start=i;
			for(int j=i;j<num.length;j++) {
				int end=j;
				int sum=0;
				sum=start==0?prefix[0]:prefix[end]-prefix[start-1];
				if(MAX<sum) {
					MAX=sum;
				}
			}
		}
		System.out.print(MAX);
	}
	
	//Kadane
	public static void Kadane(int num[]) {
		int MAX=Integer.MIN_VALUE;
		int sum=0;
		for(int i=0;i<num.length;i++) {
			sum+=num[i];
			if(sum<0) {
				sum=0;
			}
//			if(MAX<sum) {
//				MAX=sum;
//			}
			MAX=Math.max(sum,MAX);
		}
		System.out.print(MAX);
	}
	
	public static void maxSubArraySum(int[] nums) {
        int maxSoFar = nums[0];
        int currentMax = nums[0];

        for (int i = 1; i < nums.length; i++) {
            currentMax = Math.max(nums[i], currentMax + nums[i]);
            maxSoFar = Math.max(maxSoFar, currentMax);
        }
        System.out.print(maxSoFar);
    }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,-2,6,-1,3};
		int ar[] ={-11,-12,-1,0};
//		pair(arr);
//		subarr(arr);
//		Prefix(arr);
//		Kadane(arr);
		maxSubArraySum(ar);
	}

}
