import java.io.Console;
class A{
void m1(){
System.out.println("m1() from class A");
}
}
class B extends A{
public static void main(String args[]){
B b1=new B();
b1.m1();
}
}