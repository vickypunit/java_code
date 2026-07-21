import java.io.Console;
class C{
C(){
System.out.println("C() from class C");
}
}
class A extends C{
A(){
System.out.println("A() from class A");
}
}
class B extends A{
B(){
System.out.println("B() from class B");
}
public static void main(String args[]){
System.out.println("main() from class B");
B b1=new B();
}
}