import java.io.Console;
class A{
void m1(){
System.out.println("m1() from class A");
}
public static void main(String args[]){
System.out.println("main() from class A");
A b1=new A();
b1.m1();
}
}
class B  extends A{
void m1(){	// method overriding
System.out.println("m1() from class B");
}
public static void main(String args[]){
System.out.println("main() from class B");
B b1=new B();
b1.m1();
}
}
