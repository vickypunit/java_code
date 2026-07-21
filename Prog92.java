import java.awt.*;
class X extends Frame{
Button b;
TextField tf1;
Label l1;
X(){
l1=new Label("Enter your name: ");
b=new Button("CLICK");
tf1=new TextField(20);
l1.setBounds(200,60,200,30);//x,y,w,h
tf1.setBounds(200,100,200,30);
b.setBounds(200,140,200,30);
add(l1);add(tf1);add(b);
setLayout(null);
setSize(600,300);
setVisible(true);
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}