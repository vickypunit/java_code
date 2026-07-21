import java.io.Console;
class Prog14{

public static void main(String rg[]){
int num[]=new int[5];
Console c=System.console();
int i;
for(i=0;i<5;i++){
num[i]=Integer.parseInt(c.readLine("Enter numer: "));
}
i=0;
int max=num[i];
for(i=0;i<5;i++){
if(max<num[i])
max=num[i];
}
System.out.println(max);
}
}