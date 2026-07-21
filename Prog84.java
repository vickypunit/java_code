import java.awt.*;
class X extends Frame{
Button b;
X(){
b=new Button("Button1");
add(b);
setSize(600,300);
setVisible(true);
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}