import java.io.*;
class X{
public static void main(String ar[]){
try{
FileInputStream fis=new FileInputStream("d:/test.txt");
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
System.out.println("Exit");
}
}