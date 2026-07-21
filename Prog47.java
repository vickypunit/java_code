import java.io.Console;
class C{
C(){
System.out.println("C() from class C");
}
C(int i){
System.out.println("C(int "+i+") from class C");
}
public static void main(String args[]){
System.out.println("main() from class C");
C c1=new C(20);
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
B(int i){
System.out.println("B(int "+i+") from class B");
}
public static void main(String args[]){
System.out.println("main() from class B");
B b1=new B(100);
}
}