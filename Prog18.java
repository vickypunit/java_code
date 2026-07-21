//import java.io.Console;
class Prog14{
Prog14(int i){
System.out.println("Prog14(int)");
}
Prog14(char i){
System.out.println("Prog14(char)");
}
Prog14(int i,char ch){
System.out.println("Prog14(int,char)");
}
Prog14(char i,int ch){
System.out.println("Prog14(char,int)");
}
Prog14(){
System.out.println("Prog14()");
}

public static void main(String rg[]){
Prog14 ob1=new Prog14();
Prog14 ob2=new Prog14(20);
Prog14 ob3=new Prog14('A');
Prog14 ob4=new Prog14('A',100);
Prog14 ob5=new Prog14(89,'P');

}
}
