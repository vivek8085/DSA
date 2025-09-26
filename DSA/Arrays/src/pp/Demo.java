package pp;
import java.util.*;
public class Demo {
	
	public static int totalLightOnTime(int[] A, int B) {
        int total = 0;
        int prevEnd = 0;
        
        for (int i = 0; i < A.length; i++) {
            int start = A[i];
            int end = start + B;
            
            if (start < prevEnd) {
                total += end - prevEnd;
            } else {
                total += B;
            }
            prevEnd = Math.max(prevEnd, end);
        }
        return total;
    }

    public static void main(String[] args) {
        int[] A = {1, 4};
        int B = 2;
        System.out.println(totalLightOnTime(A, B));  // Output: 3
    }
}
