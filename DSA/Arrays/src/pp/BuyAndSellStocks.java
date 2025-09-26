package pp;

public class BuyAndSellStocks {
	
	public static int bass(int num[]) {
		int maxp=0,buyPrice=Integer.MAX_VALUE;
		for(int i=0;i<num.length;i++) {
			if(buyPrice<num[i]) {
				int p=num[i]-buyPrice;
				maxp=Integer.max(maxp,p);
			}else {
				buyPrice=num[i];
			}
		}
		return maxp;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int Price[]= {7,1,5,3,6,4};
		System.out.print(bass(Price));
	}

}
