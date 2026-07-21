import java.io.Console;
class A{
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