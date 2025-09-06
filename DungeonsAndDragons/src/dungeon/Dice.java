package dungeon;

import java.util.Random;

public class Dice {
	
	public int roll(int sides) {
		
		Random rand = new Random();
		
		if (sides == 4) {
			return rand.nextInt(4) + 1;
		} else if (sides == 6) {
			return rand.nextInt(6) + 1;
		} else if (sides == 8) {
			return rand.nextInt(8) + 1;
		} else if (sides == 10) {
			return rand.nextInt(10) + 1;
		} else if (sides == 12) {
			return rand.nextInt(12) + 1;
		} else if (sides == 20) {
			return rand.nextInt(20) + 1;
		} else if (sides == 100) {
			return rand.nextInt(100) + 1;
		} else {
			//System.out.println("Input a valid dice."); //DEBUG
			//System.out.println("Dice: | 4 | 6 | 8 | 10 | 12 | 20 | 100 |"); //DEBUG
			return 0;
		}
	}

}
