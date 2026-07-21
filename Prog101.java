import java.awt.*;
import java.awt.event.*;
class X extends Frame implements MouseListener,MouseMotionListener{
Button b;
X(){
b=new Button("CLICK ME");
add(b);
addMouseListener(this);
addMouseMotionListener(this);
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
System.out.println("mousePressed at: "+e.getX()+", "+e.getY());
}
public void mouseClicked(MouseEvent e) {
System.out.println("mouseClicked");
}
public void mouseMoved(MouseEvent e) {
b.setBounds(e.getX(),e.getY(),60,20);
System.out.println("mouseMoved at: "+e.getX()+", "+e.getY());
}
public void mouseDragged(MouseEvent e) {
System.out.println("mouseDraged");
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}