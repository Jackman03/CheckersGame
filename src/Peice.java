import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JComponent;

public class Peice extends JComponent {
	

	
	private int x,y;
	private int id;
	boolean isKing;

	public Peice(int x, int y,int id,boolean isKing) {
		super();
		this.x = x;
		this.y = y;
		this.id = id;
		this.isKing = isKing;
	}
	protected void draw(Graphics g,int unitSize,Color c) {
		super.paintComponent(g);
		g.setColor(c);
		
		g.fillOval(x, y, unitSize, unitSize);
	}
	
	
	@Override
	public String toString() {
		return "X cord " + x + " Y cord " + y + " id " + id; 
	}
	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
	public String getCords() {
		return x + "," + y;
	}
	

}
