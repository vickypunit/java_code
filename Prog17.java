//import java.io.Console;
class Prog14{
int n1;
static int n2;
Prog14(){
n1++;
n2++;
System.out.println("Prog14()");
}
void show(){
System.out.println("n1="+n1+"\t n2="+n2);
}
public static void main(String rg[]){
Prog14 ob1=new Prog14();
ob1.show();
Prog14 ob2=new Prog14();
ob2.show();
Prog14 ob3=new Prog14();
ob3.show();
}
}
