package Game;
import java.awt.Color;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
public class BallGame extends Frame implements MouseMotionListener{
	int circleX=200,circleY=200,circleRadius=20;
     BallGame(){
    	 addMouseMotionListener(this);
    	 setSize(800,800);
    	 setLayout(null);
    	 setTitle("Ball Game");
    	 setVisible(true);
    	 addWindowListener(new WindowAdapter() {
    		 public void windowClosing(WindowEvent e) {
    			 System.exit(0);
    		 }
    	 });
     }
     
     public void paint(Graphics g) {
    	 super.paint(g);
    	 g.setColor(Color.BLUE);
    	 g.fillOval(circleX, circleY, 2*circleRadius, 2*circleRadius);
     }
	@Override
	public void mouseDragged(MouseEvent e) {
		// TODO Auto-generated method stub
		
		
	}

	@Override
	public void mouseMoved(MouseEvent e) {
		// TODO Auto-generated method stub
		int x=e.getX();
		int y=e.getY();
		if (x > circleX + circleRadius) {
		    circleX++;
		}
		if (x < circleX + circleRadius) {
		    circleX--;
		}

		if (y > circleY + circleRadius) {
		    circleY++;
		}
		if (y < circleY + circleRadius) {
		    circleY--;
		}
		repaint();
	}
public static void main(String args[]) {
	new BallGame();
}
}
