interface Inf1{
void f1();
public abstract void f2();
abstract void f3();
}
interface Inf2{
void f4();
}
class A{
void f1(){
System.out.println("f1() from A");
}
}
class B{
void f2(){
System.out.println("f2() from B");
}
}
class C implements Inf2{
public void f4(){
System.out.println("f4() from C of Inf2");
}
}
class D implements Inf1{
public void f3(){
System.out.println("f3() from D of Inf1");
}
public void f2(){
System.out.println("f2() from D of Inf1");
}
public void f1(){
System.out.println("f1() from D of Inf1");
}
}
class E implements Inf1,Inf2{
public void f3(){
System.out.println("f3() from E of Inf1");
}
public void f1(){
System.out.println("f1() from E of Inf1");
}
public void f2(){
System.out.println("f2() from E of Inf1");
}
public void f4(){
System.out.println("f4() from E of Inf2");
}
}
class F extends B implements Inf1,Inf2{
public void f3(){
System.out.println("f3() from F ");
}
public void f1(){
System.out.println("f1() from F ");
}
public void f2(){
System.out.println("f2() from F ");
}
public void f4(){
System.out.println("f4() from F ");
}
}
class Test{
public static void main(String args[]){
A a1=new A();
a1.f1();
B b1=new B();
//b1.f1();
b1.f2();
Inf1 ob1=new F();
Inf2 ob2=new F();
ob1.f1();ob1.f2();ob1.f3();
//ob1.f4();
//ob2.f1();ob2.f2();ob2.f3();
ob2.f4();
F ob3=new F();
ob3.f1();
ob3.f2();
ob3.f3();
ob3.f4();
}
}