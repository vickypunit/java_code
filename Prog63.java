class MyEx extends Exception{
MyEx(String s){
super(s);
}
}
class Test{
void m1() throws MyEx{
System.out.println("void m1() throws MyEx called");
}
void m2() throws NumberFormatException{
System.out.println("void m2() throws NumberFormatException called");
} 4(){
System.out.println("void m4() called");
}
public static void main(String rr[]) throws MyEx{
Test ob=new Test();
ob.m1();
ob.m2();
try{
ob.m3();
}catch(Exception e){
System.out.println(e);
}
ob.m4();
System.out.println("exit");
}
}