final class A{
final int NUM=20;
void m1(){}
void m2(){
//NUM=30;
System.out.println("m2() from A");
}
final void m4(){
System.out.println("m4() from A");
}
}
class B extends A{
void m1(){
System.out.println("m1() from B");
}
void m3(){
System.out.println("m3() from B");
}
void m4(){
System.out.println("m4() from B");
}
public static void main(String ar[]){
System.out.println("main from B");
B b1=new B();
b1.m1();
b1.m2();
b1.m3();
A a1=new B();
a1.m1();
a1.m2();
//a1.m3();
}
}