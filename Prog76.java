import java.io.*;
class X{
public static void main(String ar[]){
try{
Console c=System.console();
String file=c.readLine("Enter File which you want to read: ");
FileInputStream fis=new FileInputStream(file);
int ch=fis.read();
while(ch!=-1){
System.out.print((char)ch);
ch=fis.read();
}
}
catch(FileNotFoundException e){
System.out.println(e);
}
catch(IOException e){
System.out.println(e);
}
//System.out.println("Exit");
}
}