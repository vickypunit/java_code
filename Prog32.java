import java.io.Console;
class Prog14{
public static void main(String rg[]){
Console c=System.console();
int num[]=new int[5];
for(int i=0;i<5;i++){
num[i]=Integer.parseInt(c.readLine("Enter a num: "));
}
//for(int i=0;i<10;i++){
int i=0;
while(i<5){
if(num[i]%2==0){
i++;
continue;
}
System.out.println(num[i]);
i++;
}

}
}