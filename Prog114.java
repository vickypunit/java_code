import java.awt.*;
import javax.swing.*;
class X extends JFrame{
JTextArea ta;
JCheckBox cb1,cb2;
X(){
ta=new JTextArea();
cb1=new JCheckBox();
ta.setFont(new Font("Arial",Font.BOLD,50));
//add(ta);
setSize(1000,1500);
setVisible(true);
setLayout(null);
ta.setBounds(150,150,500,300);
cb1.setBounds(450,150,100,100);
cb1.setFont(new Font("Arial",Font.BOLD,50));
cb1.setLabel("Hob1");
add(cb1);
}

public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}