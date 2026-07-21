import java.awt.*;
import java.awt.event.*;
class X extends Frame implements WindowListener{
X(){
addWindowListener(this);
setLayout(null);
setSize(500,300);
setVisible(true);
}
public void windowDeactivated(WindowEvent e) {
System.out.println("Deactivated");
}
public void windowActivated(WindowEvent e) {
System.out.println("Activated");
}
public void windowDeiconified(WindowEvent e) {
System.out.println("Deiconified");
}
public void windowIconified(WindowEvent e) {
System.out.println("Iconified");
}
public void  windowClosed(WindowEvent e){
System.out.println("Closed");
}
public void windowClosing(WindowEvent e){
System.out.println("Closing");
System.exit(0);
}
public void windowOpened(WindowEvent e) {
System.out.println("Opened");
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}