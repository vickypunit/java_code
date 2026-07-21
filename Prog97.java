import java.awt.*;
import java.awt.event.*;
class X extends Frame implements ActionListener{
Button b1,b2;
TextField tf1,tf2;
Label l1,l2,l3;
X(){
setFont(new Font("Arial",Font.PLAIN,40));
l1=new Label("N1: ");l2=new Label("N2: ");l3=new Label("RESULT: ");
b1=new Button("ADD");b2=new Button("SUB");
tf1=new TextField();tf2=new TextField();
l1.setBounds(200,200,60,50);l2.setBounds(200,260,60,50);
tf1.setBounds(280,200,200,50);tf2.setBounds(280,260,200,50);
b1.setBounds(300,320,150,50);b2.setBounds(480,320,150,50);
l3.setBounds(320,400,800,50);
b1.addActionListener(this);
b2.addActionListener(this);
add(l1);add(tf1);add(b1);
add(l2);add(tf2);add(b2);add(l3);
setLayout(null);
setSize(1500,1000);
setVisible(true);
}
public void actionPerformed(ActionEvent e){
String s1=tf1.getText();
String s2=tf2.getText();
int n1=0,n2=0;
try{
n1=Integer.parseInt(s1);
n2=Integer.parseInt(s2);
if(e.getSource()==b1)
l3.setText("RESULT: "+(n1+n2));
if(e.getSource()==b2)
l3.setText("RESULT: "+(n1-n2));
}catch(NumberFormatException e1){
l3.setText("Numbers should be in digits");
//System.out.println("Numbers should be in digits");
}
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}