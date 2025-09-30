package javaprograms;

public class B {
	int xb=40;
	public void m2(){
		System.out.println("I am m2 of class B ");
	}
	public void m3() {
		System.err.println("I am m3 of class B");
	}
	public void m4() {
System.out.println(this.xb);
}
	public static void main(String[] args) {
		new B().m4();
	}	

}
