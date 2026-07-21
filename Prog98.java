import java.awt.*;
import java.awt.event.*;
class X extends Frame implements MouseListener{
X(){
addMouseListener(this);
setLayout(null);
setSize(500,300);
setVisible(true);
}
public void  mouseExited(MouseEvent e){
System.out.println("mouseExited");
}
public void mouseEntered(MouseEvent e) {
System.out.println("mouseEntered");
}
public void mouseReleased(MouseEvent e){
System.out.println("mouseReleased");
}
public void mousePressed(MouseEvent e) {
System.out.println("mousePressed");
}
public void mouseClicked(MouseEvent e) {
System.out.println("mouseClicked");
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}