package dungeon;

import java.util.Scanner;

public class NpcGrabber {

	public static void main(String[] args) {
		char userChoice = ' ';
		String userString = " ";

		NpcCreater npc = new NpcCreater(10, "Human", "Fighter");
		Scanner scnr = new Scanner(System.in);

		System.out.println("Default or Random?");
		userString = scnr.nextLine();

		if (userString.equals("default") || userString.equals("d")) { //if typed "default", prints out a default created Race, Class, and Stats.
			npc.getDefaultNpc(); //Accessor method that prints out all default values entered in NpcCreater() parameter.
			System.out.println();
			
		} else if (userString.equals("random") || userString.equals("r")) { //if typed "random", enters random npc generator.

			while (userChoice != 'n') { //simple "yes" to enter, "no" to stop.
				System.out.println("\n" + npc.raceRoll() + " " + npc.classRoll());
				npc.fullNpcStatBuilder(); //This method generates random values for each stats with a d20.
				System.out.println("Strength: " + npc.getStrength());
				System.out.println("Dexterity: " + npc.getDexterity());
				System.out.println("Constitution: " + npc.getConstitution());
				System.out.println("Intelligence: : " + npc.getIntelligence());
				System.out.println("Charisma: " + npc.getCharisma());
				System.out.println("Wisdom: " + npc.getWisdom());
				
				System.out.println("\nGenerate Another? Type y (Yes) or n (No)");
				userChoice = scnr.next().charAt(0);
				if (userChoice == 'y') {
					continue;
				}
			}
		}
		System.out.println(npc.d4Roll(1));
		
		scnr.close();
	}

}
