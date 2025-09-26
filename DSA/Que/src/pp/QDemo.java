package pp;
import java.util.*;
public class QDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Queue<Integer> q=new LinkedList<>();
//		q.add(2);
//		q.addAll(que);
//		System.out.print(q);
		A a=new D();
		a.eat();
	}

}

class A{
	void eat() {
		System.out.print("any");
	}
}

class D extends A{
	void eat() {
		System.out.print("grass");
	}
}