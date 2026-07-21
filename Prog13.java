import java.io.Console;
class Prog13{
int n1;
static int n2;
public static void main(String rg[]){
Prog13 ob1=new Prog13();
ob1.accept();
ob1.m1();
}
void m1(){
System.out.println("n1= "+n1+"\t n2= "+n2+"\t"+(n1+n2));
}
void accept(){
Console c=System.console();
n1=Integer.parseInt(c.readLine("Enter 1st Number: "));
n2=Integer.parseInt(c.readLine("Enter 2nd Number: "));
}
}
