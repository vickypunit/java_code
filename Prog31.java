import java.io.Console;
class Prog14{
public static void main(String rg[]){
Console c=System.console();
int num[]=new int[10];
for(int i=0;i<10;i++){
num[i]=Integer.parseInt(c.readLine("Enter a num: "));
}
for(int i=0;i<10;i++){
if(num[i]%2==0)
continue;
System.out.println(num[i]);
}

}
}