//import java.io.Console;
class Prog14{
static int num;char cha;
Prog14(int i){
num=i;
num++;
}
Prog14(char i){
cha=i;
}
Prog14(int i,char ch){
num=i;cha=ch;
num++;
}
Prog14(char ch,int i){
num=i;cha=ch;
}
void show(){
System.out.println("num= "+num+"\t cha="+cha);
}
public static void main(String rg[]){
Prog14 ob1=new Prog14(30);
Prog14 ob2=new Prog14(20);
Prog14 ob3=new Prog14('A');
Prog14 ob4=new Prog14('A',100);
Prog14 ob5=new Prog14(89,'P');
ob1.show();ob2.show();ob3.show();ob4.show();ob5.show();
}
}