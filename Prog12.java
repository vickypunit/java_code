import java.io.Console;
class Prog12{
int n1;
static int n2;
public static void main(String rg[]){
Prog12 ob1=new Prog12();
}
void m1(){
System.out.println("n1= "+n1+"\t n2= "+n2+"\t"+(n1+n2));
}
static void m2(){
Prog12 ob1=new Prog12();
System.out.println("n1= "+ob1.n1+"\t n2= "+n2+"\t"+(ob1.n1+n2));
}
}
