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
public static void main(String args[]){
System.out.println("main() from class B");
B b1=new B();
b1.m1();
}
}
class C extends B{
public static void main(String args[]){
System.out.println("main() from class C");
C b1=new C();
b1.m1();
}

}