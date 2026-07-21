import java.io.*;
class X{
public static void main(String ar[]){
try{
Console c=System.console();
String sfile=c.readLine("Enter File which you want to read: ");
FileInputStream fis=new FileInputStream(sfile);
int ch=fis.read();
int cnt=0;
int a=0,e=0,i=0,o=0,u=0;
while(ch!=-1){
char tmp=(char)ch;
//if(tmp=='a'||tmp=='A'||tmp=='e'||tmp=='E'||tmp=='i'||tmp=='I'||tmp=='o'||tmp=='O'||tmp=='u'||tmp=='U'){
switch(tmp){
case 'a':
case 'A': a++;break;
case 'e': 
case 'E':e++;break;
case 'i': 
case 'I':i++;break;
case 'o': 
case 'O':o++;break;
case 'u': 
case 'U':u++;break;
}
ch=fis.read();
}
cnt=a+e+i+o+u;
System.out.println("Total Vowel 'A' are: "+a);
System.out.println("Total Vowel 'E' are: "+e);
System.out.println("Total Vowel 'I' are: "+i);
System.out.println("Total Vowel 'O' are: "+o);
System.out.println("Total Vowel 'U' are: "+u);
System.out.println("Total Vowels are: "+cnt);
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