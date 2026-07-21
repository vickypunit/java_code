import java.awt.*;
class X extends Frame{
Button b1,b2;
TextField tf1,tf2;
Label l1,l2;
X(){
l1=new Label("N1: ");l2=new Label("N2: ");
b1=new Button("ADD");b2=new Button("SUB");
tf1=new TextField();tf2=new TextField();
l1.setBounds(200,60,30,30);l2.setBounds(200,100,30,30);
tf1.setBounds(250,60,200,30);tf2.setBounds(250,100,200,30);
b1.setBounds(200,150,100,30);b2.setBounds(350,150,100,30);
add(l1);add(tf1);add(b1);
add(l2);add(tf2);add(b2);
setLayout(null);
setSize(600,300);
setVisible(true);
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}