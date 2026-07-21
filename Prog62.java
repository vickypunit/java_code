class MyEx extends Exception{
MyEx(String s){
super(s);
//System.out.println(s);
}
}
class Test{
public static void main(String rr[]){
try{
if(rr.length<1){
throw new MyEx("Hello! I thrown this");
}
}catch(MyEx e){
System.out.println(e);
}
for(String r : rr){
System.out.println(r);
}
System.out.println("exit");
}
}