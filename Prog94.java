import java.awt.*;
import java.awt.event.*;
class X extends Frame implements ActionListener{
Button b1;
X(){
setFont(new Font("Bookman Old",Font.BOLD,70));
b1=new Button("CLICK ME");
b1.setBounds(500,700,600,80);
add(b1);
b1.addActionListener(this);
//b1.addActionListener(new ActionListener());
setLayout(null);
setSize(1500,1000);
setVisible(true);
}
public void actionPerformed(ActionEvent e){
System.out.println("Hello! How are you?");
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}