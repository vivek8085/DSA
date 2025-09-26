package pp;
import java.util.*;
public class Reverse {
	
	public static void swap(int num[],int start,int end) {
		while(start<=end) {
			int t=num[start];
			num[start]=num[end];
			num[end]=t;
			start++;
			end--;
		}
	}
	
	public static void Reverse(int num[]) {
		int start=0,end=num.length-1;
		swap(num,start,end);
	}
	
	public static void At_M(int num[],int m) {
		int start=m+1,end=num.length-1;
		swap(num,start,end);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,3,4,5,6};
		Reverse(arr);
		At_M(arr,3);
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]);
		}
	}

}
