/**
 * This is the program comment section, it houses all 
 * information related to the software below. 
 * 
 * This program simply displays "I love Java" to the 
 * screen as well as my signature in the lower right 
 * hand corner.
 */

import acm.program.*;
import acm.graphics.*;
import java.awt.Color;

public class CS106A_ILoveJavaExercise extends GraphicsProgram
{
	public void run()
	{ 
		createLoveLabel(); 
		createSigLabel();
	}
	
	
	private void createLoveLabel()
	{
		GLabel label = new GLabel("I love Java", 100, 75);
		label.setFont("SansSerif-36");
		label.setColor(Color.PINK);
		add(label);
	}
	
	
	private void createSigLabel()
	{
		GLabel label = new GLabel("Noah Pope", 600, 500);
		label.setFont("Serif");
		label.setColor(Color.BLUE);
		add(label);
	}
}