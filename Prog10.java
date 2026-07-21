import java.io.Console;
class Prog10{
public static void main(String rg[]){
Prog10 ob1=new Prog10();
ob1.square();
ob1.accept();
ob1.square();
}
int num;
void accept(){
Console c=System.console();
String n=c.readLine("Enter a Number: ");
num=Integer.parseInt(n);
}
void square(){
System.out.println(num*num);
}
}
