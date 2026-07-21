import java.io.*;
class Prog16{
public static void main(String args[]){
Prog16 ob=new Prog16();
ob.accept();
ob.sum(ob.n1);
}

int n1;
static int n2;

void accept(){
Console c=System.console();
String num1=c.readLine("Enter 1st number");
String num2=c.readLine("Enter 2nd number");
n1=Integer.parseInt(num1);
n2=Integer.parseInt(num2);
}

static void sum(int a){
System.out.println(a+n2);
}
}