abstract class A{
abstract void m1();
void m2(){
System.out.println("m2() from A");
}
public static void main(String ar[]){
System.out.println("m ain from A");
A a1=new A();
}
}