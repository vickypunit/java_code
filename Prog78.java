import java.io.*;
class X{
public static void main(String ar[]){
try{
Console c=System.console();
String sfile=c.readLine("Enter File which you want to copy: ");
String dfile=c.readLine("Enter File where you want to write: ");
FileInputStream fis=new FileInputStream(sfile);
FileOutputStream fos=new FileOutputStream(dfile);
int ch=fis.read();
while(ch!=-1){
fos.write(ch);
//System.out.print((char)ch);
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