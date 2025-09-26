package pp;
import java.util.*;
public class Sorting {
	
	public static void BubbleSort(int arr[]) {
//		int max=arr[0];
		for(int i=0;i<arr.length-1;i++) {
			for(int j=0;j<arr.length-1-i;j++) {
				if(arr[j]>arr[j+1]) {
					int t=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=t;
				}
			}
		}
		for(int x:arr) {
			System.out.print(x+" ");
		}
	}
	
	static void Selection(int arr[]) {
		for(int i=0;i<arr.length-1;i++) {
			int min=i;
			for(int j=i+1;j<=arr.length-1;j++) {
				if(arr[min]>arr[j]) {
					min=j;
				}
			}
			int t=arr[min];
			arr[min]=arr[i];
			arr[i]=t;
		}
		
		
		for(int x:arr) {
			System.out.print(x+" ");
		}
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int ar[]= {0,2,5,4,1};
//		BubbleSort(ar);
		Selection(ar);
	}

}
