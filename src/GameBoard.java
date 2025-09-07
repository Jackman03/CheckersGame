import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;
import javax.swing.*;

public class GameBoard extends JPanel implements MouseListener , ActionListener{
	
	static final int BOARD_WIDTH = 800;
	static final int BOARD_HEIGHT = 800;
	static final int UNIT_SIZE = 100;
	
	static final int MAX_PEICES = 12;
	
	static final int PEICE_SIZE = 50;
		
	int CurSelected = 0;
	
	boolean isRed = false;
	
	int oldX,oldY;
	
	int RedScore = 0;
	int BlackScore = 0;
	
	boolean turn = false;
	
	JButton printCords = new JButton("Print Cords");
	JButton randomCords = new JButton("Random Cords");
	
	int boardMatrix[][] = new int[BOARD_WIDTH/UNIT_SIZE][BOARD_HEIGHT/UNIT_SIZE];
	Peice RedPeices[];
	Peice BlackPeices[];
	GameBoard(){
		this.setPreferredSize(new Dimension(BOARD_WIDTH,BOARD_HEIGHT));
		this.setFocusable(true);
		this.addMouseListener(this);
		
		this.add(printCords);
		this.add(randomCords);
		
		printCords.addActionListener(this);
		randomCords.addActionListener(this);
			
		RedPeices  = new Peice[MAX_PEICES];
		
		BlackPeices  = new Peice[MAX_PEICES];
		
		//2 options. read in the cords rom a file or start a new games
		for(int i = 0; i < MAX_PEICES; i ++) {
			//create 12 red and 12 black
			BlackPeices[i] = new Peice(0,0,i,false);
			this.add(BlackPeices[i]);
			
			RedPeices[i] = new Peice(0,0,i,false);
			this.add(RedPeices[i]);
	
		}

		createMatrixBoard();
		
		
		String file = "cords.csv";		
		setUpBoard(file);

		
	}
	
	private void setUpBoard(String File) {
		
		BufferedReader fileReader;
		
		String line = "";
		
		
		try {
			
			fileReader = new BufferedReader(new FileReader(File));	
			
			line = fileReader.readLine();
			
			int x = 0;
			int y = 0;
			
			int numBlack = 0;

			int numRed = 0;
			
			int count = 1;
			
			String[] cords = line.split(",");
			
			
			while(line != null) {
				
				
				//for each line we split into 2 parts then parse them into intss
				cords = line.split(",");
				
				x = Integer.parseInt(cords[0]);
						
				y = Integer.parseInt(cords[1]);//draw the peices on the board
				
				

	
				if(count > 12) {
			
					RedPeices[numRed].setX(x);
					RedPeices[numRed].setY(y);	
					numRed++;	
				}
				
				else {
					
					BlackPeices[numBlack].setX(x);
					BlackPeices[numBlack].setY(y);
					numBlack++;
				}
				
				count++;
				
				x = 0;
				
				y = 0;
				
				line = fileReader.readLine();

			}
			
			
			
		}
		catch(Exception e) {
			//e.printStackTrace();
		}
		
	}
	
	//prints the cords of all the peices
	private void printCords(){
		
		for(int i = 0; i < MAX_PEICES; i ++) {
			System.out.println(BlackPeices[i].getCords());
		}

		for(int i = 0; i < MAX_PEICES; i ++) {
			System.out.println(RedPeices[i].getCords());
		}
		
	}
	
	private void randomCords() {
		//this method will set a random number of peices to random cords
		
		Random rand = new Random();
		int numP = 0;
		
		int randomX = 0;
		int randomY = 0;
     
		
       for(int i = 0; i < MAX_PEICES; i ++) {
    	   //there will be a 1 in 3 chance the peice will be kicked off the board
    	   numP = rand.nextInt(3);
    	   
    	   //lets do the black peices first
    	   
    	   
    	   if(numP != 0) {
    		   
    		   //select a nun from 0-7 then add 25
    		   randomX = rand.nextInt(8);
    		   randomY = rand.nextInt(8);
    		   
    		   while(boardMatrix[randomX][randomY] == 1) {
    			   randomX = rand.nextInt(8);
        		   randomY = rand.nextInt(8);
    		   }
    		   
    		   //if its at an invalid position we try again
    		   
    		   
    		   randomX = (randomX * 100) + 25;
    		   randomY = (randomY * 100) + 25;
    		   
    		   BlackPeices[i].setX(randomX);
        	   BlackPeices[i].setY(randomY);
        	   //repeat for the red peices
        	   
        	   randomX = rand.nextInt(8);
    		   randomY = rand.nextInt(8);
    		   
    		   while(boardMatrix[randomX][randomY] == 1) {
    			   randomX = rand.nextInt(8);
        		   randomY = rand.nextInt(8);
    		   }
    		   
    		   //if its at an invalid position we try again
    		   
    		   
    		   randomX = (randomX * 100) + 25;
    		   randomY = (randomY * 100) + 25;
    		   
    		   RedPeices[i].setX(randomX);
    		   RedPeices[i].setY(randomY);
        	   repaint();
        	   
        	   
        	   repaint();
    	   }
    	   
    	   //remove the peice off the screen and add points to the red score
    	   else {
    		   BlackPeices[i].setX(-800);
				BlackPeices[i].setY(-800);
				RedScore++;
				
				
				RedPeices[i].setX(-800);
				RedPeices[i].setY(-800);
				BlackScore++;
    	   }
    	   
    
    	   
    	   
    	   System.out.println(numP);
       }
		
		
	}
	
	private void createMatrixBoard() {
		int num = 0;
		for(int i = 0; i < BOARD_HEIGHT/UNIT_SIZE; i ++) {
	
			num++;
			for(int j = 0; j < BOARD_WIDTH/UNIT_SIZE; j ++) {
				if(num%2 == 0) {	//generate a red square with a black peic
					boardMatrix[i][j] = 0;	
				}
				else {	//generate a black square with a red peice
					boardMatrix[i][j] = 1;
				}
				num++;
			}
		}
	}
	
	public void drawScore(Graphics g) {
		g.setColor(Color.black);
		g.setFont(new Font ("Comic Sans",Font.BOLD,15));
		FontMetrics m = getFontMetrics(g.getFont());
		g.drawString(""+BlackScore, 50, 50);
		g.drawString("" + RedScore, 750, 750);
	}
	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		makeBoard(g);
		
		drawScore(g);
		
		
		
		
		for(int i = 0; i < MAX_PEICES; i ++) {
			BlackPeices[i].setX(BlackPeices[i].getX());
			BlackPeices[i].setY(BlackPeices[i].getY());
			
			//if the peice has not been eleminated place it on the board
			if(BlackPeices[i].getId() != -1) {
				BlackPeices[i].draw(g, PEICE_SIZE,Color.BLACK);
			}
			
			//if it has then sent it to the shaow relm
			else {
				BlackPeices[i].setX(-800);
				BlackPeices[i].setY(-800);
			}
			
			
			
			RedPeices[i].setX(RedPeices[i].getX());
			RedPeices[i].setY(RedPeices[i].getY());
			
			if(RedPeices[i].getId() != -1) {
				RedPeices[i].draw(g, PEICE_SIZE,Color.RED);
			}
			else {
				RedPeices[i].setX(-800);
				RedPeices[i].setY(-800);
			}
			
			
			
					
		}
	}
	
	
	public void makeBoard(Graphics g) {
		int num = 0;
		
		for(int i = 0; i < BOARD_HEIGHT/UNIT_SIZE; i ++) {
			for(int j = 0; j < BOARD_WIDTH/UNIT_SIZE; j ++) {
				
				if(boardMatrix[i][j] == 0) {	//generate a white tile
					g.setColor(Color.white);
				}
				
				else {	//generate a brownish
					Color boardColor2 = new Color(191, 134, 119);
					g.setColor(boardColor2);
				}
				g.fillRect(j*UNIT_SIZE, i*UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
			}
		}
		
		//printCords();
	}
	
	@Override	//unused method
	public void mouseClicked(MouseEvent e) {
		if(CurSelected == -1) {
			return;
		}
		
		//use this method to select a peice
		
		if(isRed) {
			System.out.println(RedPeices[CurSelected].getId() + " selected");
		}
		
		else {
			System.out.println(BlackPeices[CurSelected].getId() + " selected");
		}
	}
       

	@Override
	public void mousePressed(MouseEvent e) {
		
		
		//a true turn means black, false turn means red
		
		int mouseX = e.getX();
        int mouseY = e.getY();
      
        for(int p = 0; p < MAX_PEICES; p ++) {
        	      	
        	if(mouseX >= BlackPeices[p].getX() && mouseX <= BlackPeices[p].getX() + PEICE_SIZE && 
        			mouseY >= BlackPeices[p].getY() && mouseY <= BlackPeices[p].getY() + PEICE_SIZE) {
        		//System.out.println("Black peice " + BlackPeices[p].getId() + " clicked");
        		
        		if(turn) {
        			CurSelected = p;
            		oldX = BlackPeices[p].getX() / 100;
            		oldY = BlackPeices[p].getY() / 100;
            		isRed = false;
        		}
        		
        		else {
        			System.out.println("its not your turn!");
        		}
        		
        		
        	}
        	
        	else if(mouseX >= RedPeices[p].getX() && mouseX <= RedPeices[p].getX() + PEICE_SIZE && 
        			mouseY >= RedPeices[p].getY() && mouseY <= RedPeices[p].getY() + PEICE_SIZE) {
        		//System.out.println("Red peice " + RedPeices[p].getId() + " clicked");
        		
        		if(!turn) {
        			CurSelected = p;
            		oldX = RedPeices[p].getX() / 100;
            		oldY = RedPeices[p].getY() / 100;
            		isRed = true;
        		}
        		else {
        			System.out.println("its not your turn!");
        		}
        		
        	}
        }
	}




	@Override
	public void mouseReleased(MouseEvent e) {
		
		if(CurSelected == -1) {
			return;
		}
		
		
		boolean validMove = true;
		
		int mouseX = e.getX();
        int mouseY = e.getY();
        
        
        int newX = 0;
        int newY = 0;
        
        //the x cords of the mouse
        newX = mouseX / 100;
        newY = mouseY / 100;
        
        boolean LongJump = false;
        
    	
		//set the avalible moves as any squares diaginal
		
		//varibles for the 2 possible positions
		int posX1,posY1,posX2,posY2;

		//we want a new method. get the current position and caculate all the avalible squares before we move
		
		//first step is to determins if a square is red or black. red moves upward and black can move downward
		
		int index = 0;
		
		if(isRed) {
			
			
		
			//determine the new possible positions of new
			posX1 = oldX - 1;
			posY1 = oldY - 1;
			
			//now lets set the next x and y. these are x+1 and y-1
			
			posX2 = oldX + 1;
			posY2 = oldY -1;
			

			//the first step is to determint if a peice is in the location of a possible move
			
			
			
			//lets check if these cords are the position of a black peice
			
			
			if(newX == posX1 -1 && newY == posY1 -1) {
				//determine if we are going for a long jump
				System.out.println("Long Jump");
				
				//check if there is a black peice in the way
				
				for(int i = 0; i < MAX_PEICES; i ++) {
					//lets try another method where we use new X
					//determing if there is a peice in the math
					if((posX1 * 100 + 25) == BlackPeices[i].getX() && (posY1 * 100 + 25) == BlackPeices[i].getY()) {
						
						
						posX1 = oldX - 1;
						posY1 = oldY - 1;
						
						index = i;
						
						LongJump = true;

					}
					
				}
				
				
			}
			
			if(newX == posX2 +1 && newY == posY2 -1) {
				//determine if we are going for a long jump
				System.out.println("Long Jump");
				
				//check if there is a black peice in the way
				
				for(int i = 0; i < MAX_PEICES; i ++) {
					
					//determing if there is a peice in the math
					if((posX2 * 100 + 25) == BlackPeices[i].getX() && (posY2 * 100 + 25) == BlackPeices[i].getY()) {
						
						//first lets check if there is NOT a peice in the long jump location
						posX2 = oldX + 1;
						posY2 = oldY - 1;
						
						index = i;
						
						LongJump = true;

	
					}
					
				}
				
				
			}		
			//check if the move is one of the valid positions. if its not set as invalid move
			
			if(newX == posX1 && newY == posY1 || newX == posX2 && newY == posY2 || LongJump == true) {
				
				newX = newX * 100 + 25;
                newY = newY * 100 + 25;
                
                //determine if the new cords are the location of a current peice
                for(int i = 0; i < MAX_PEICES; i ++) {
    				
                	//determint if there is a peice in the path
                	//if there is a red peice in the path or if there is a black peice in the path
    				if(newX == RedPeices[i].getX() && newY == RedPeices[i].getY() 
    						||(newX == BlackPeices[i].getX() && newY == BlackPeices[i].getY() && LongJump == false)) {
    				
    					System.out.println("no valid moves for this peice");
    					return;
    				}

    			}
                
                if(LongJump) {

                	for(int i = 0; i < MAX_PEICES; i ++) {

        				if(newX == BlackPeices[i].getX() && newY == BlackPeices[i].getY()){
        					System.out.println("no valid moves for this peice");
        					return;
        				}

        			}
                	
                	
                	
                	System.out.println(" Black peice: " +BlackPeices[index].getId() + " captured");
					//BlackPeices[i].
					
					
					
					RedScore++;
					BlackPeices[index].setId(-1);
                }
				
				
				System.out.println("valid move");
				RedPeices[CurSelected].setX(newX);
                RedPeices[CurSelected].setY(newY);
                repaint();
                //reset the valuess
                CurSelected = -1;
                oldX = 0;
                oldY = 0;
                //switch to the next turn
                turn = true;
			}
			
			else {
				System.out.println("Invalid move");
			}
			
		}
		//black peice
		else {

			posX1 = oldX - 1;
			posY1 = oldY + 1;
			
		
			
			posX2 = oldX + 1;
			posY2 = oldY + 1;
			
			
			
			if(newX == posX1 -1 && newY == posY1 +1) {
				//determine if we are going for a long jump
				System.out.println("Long Jump");
				
				//check if there is a black peice in the way
				
				for(int i = 0; i < MAX_PEICES; i ++) {
					
					//determing if there is a peice in the math
					if((posX1 * 100 + 25) == RedPeices[i].getX() && (posY1 * 100 + 25) == RedPeices[i].getY()) {
						
						posX1 = oldX - 1;
						posY1 = oldY + 1;
						LongJump = true;
						index = i;
						
					}
					
				}
				
				
			}
			
			if(newX == posX2 +1 && newY == posY2 +1) {
				//determine if we are going for a long jump
				System.out.println("Long Jump");
				
				//check if there is a black peice in the way
				
				for(int i = 0; i < MAX_PEICES; i ++) {
					
					//determing if there is a peice in the math
					if((posX2 * 100 + 25) == RedPeices[i].getX() && (posY2 * 100 + 25) == RedPeices[i].getY()) {
						
						posX2 = oldX + 1;
						posY2 = oldY + 1;
						LongJump = true;
						index = i;
					}
					
				}
				
				
			}
			
			
			if(newX == posX1 && newY == posY1 || newX == posX2 && newY == posY2 || LongJump == true) {
				
				newX = newX * 100 + 25;
                newY = newY * 100 + 25;
                
                for(int i = 0; i < MAX_PEICES; i ++) {
    				
                	//determint is there is a peice in the path. This is applied for both red and black peices
    				if(newX == BlackPeices[i].getX() && newY == BlackPeices[i].getY() 
    						||(newX == RedPeices[i].getX() && newY == RedPeices[i].getY() && LongJump == false)) {
    					System.out.println("no valid moves for this peice");
    					return;
    				}

    			}
                
                if(LongJump) {
                	
                	
                	for(int i = 0; i < MAX_PEICES; i ++) {

        				if(newX == RedPeices[i].getX() && newY == RedPeices[i].getY()){
        					System.out.println("no valid moves for this peice");
        					return;
        				}

        			}
                	System.out.println(" Red peice: " +RedPeices[index].getId() + " captured");
					BlackScore++;
					RedPeices[index].setId(-1);
                }
				
				
				System.out.println("valid move");
				BlackPeices[CurSelected].setX(newX);
				BlackPeices[CurSelected].setY(newY);
                repaint();
                //reset the valuess
                CurSelected = -1;
                oldX = 0;
                oldY = 0;
                //switch to the next turn
                turn = false;
			}
			
			else {
				System.out.println("Invalid move");
			}
		}
	}





	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
		if(e.getSource() == printCords) {
			printCords();
		}
		
		else if(e.getSource() == randomCords) {
			System.out.println("Generating random cords!");
			randomCords();
		}
		
	}
	
	
	
}
	
	
