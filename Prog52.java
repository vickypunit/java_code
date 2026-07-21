interface Inf1{
void m1();
}
interface Inf2{
void m2();
}
class A implements Inf1,Inf2{
public void m1(){
System.out.println("m1() from A of Inf1");
}
public void m2(){
System.out.println("m2() from A");
}
public static void main(String ar[]){
System.out.println("Test");
A a1=new A();
a1.m1();
a1.m2();
Inf1 ob1=new A();
ob1.m1();//ob1.m2();
Inf2 ob2=new A();
//ob2.m1();
ob2.m2();
}
}