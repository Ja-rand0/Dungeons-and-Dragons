package dungeon;

import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;

public class NpcCreater {
	private String npcClass;
	private String npcRace;
	private int level;
	private int randNum;
	private int strength;
	private int dexterity;
	private int constitution;
	private int intelligence;
	private int charisma;
	private int wisdom;
	private int[] nums = {0, 0, 0, 0};
	private int numHolder;
	private int numTotal;
	private Random rand = new Random();
	
	public NpcCreater(int defaultStats, String defaultRace, String defaultClass) { //IDEA: instead of default, could manual
			npcRace = defaultRace;
			npcClass = defaultClass;
			level = 1; //Preset Lvl until I decide to implement more on the level system
			strength = defaultStats;
			dexterity = defaultStats;
			constitution = defaultStats;
			intelligence = defaultStats;
			charisma = defaultStats;
			wisdom = defaultStats;
	}
	
	public String raceRoll() { //Rolls for races stored in an array. No traits automated yet.
		String[] raceList = {"Human", "Orc", "Elf", "Sea-Elf", "Tabaxis", "DragonBorn", "Dwarf", "Gnome", "Hobgoblin"};
		return raceList[rand.nextInt(raceList.length - 1)];
	}
	
	public String classRoll() { //Rolls for different classes from an array. Assume all Lvl 0 for now
		String[] classList = {"Fighter", "Barbarian", "Rogue", "Ranger", "Bard", "Cleric", "Monk",
				"Paladin", "Druid", "Wizard", "Sorcerer", "Warlock"};
		return classList[rand.nextInt(classList.length - 1)];
	}
	
	public int lvlRoll(int lvlLimit) { //Rolls for a random level, with the parameter being the limit of the level. 
		level = rand.nextInt(lvlLimit);
		
		return 0;
	}
	
	public void fullNpcStatBuilder() {
		strength = statDiceRoll(); //Roll 
		dexterity = statDiceRoll();
		constitution = statDiceRoll();
		intelligence = statDiceRoll();
		charisma = statDiceRoll();
		wisdom = statDiceRoll();
	}
	
	public int statDiceRoll() {
		
		numTotal = 0;
		numHolder = 0;
		
		for (int i = 0; i < 4; ++i) {
			nums[i] = d6Roll(1);
		}
		
		numHolder = nums[0];
		for (int i = 0; i < nums.length; ++i) {
			if (numHolder >= nums[i]) {
				numHolder = nums[i];
			}
			numTotal += nums[i];
		}
		
		return numTotal - numHolder;
	}
	
	public void getDefaultNpc() { //IDEA: Parameters could be used for specific character details.
		System.out.println(npcRace + " " + npcClass);
		System.out.println("Strength: " + strength);
		System.out.println("Dexterity: " + dexterity);
		System.out.println("Constitution: " + constitution);
		System.out.println("Intelligence: : " + intelligence);
		System.out.println("Charisma: " + charisma);
	}
	
	public int getStrength() {
		return strength;
	}
	
	public int getDexterity() {
		return dexterity;
	}
	
	public int getConstitution() {
		return constitution;
	}

	public int getIntelligence() {
		return intelligence;
	}

	public int getCharisma() {
		return charisma;
	}
	
	public int getWisdom() {
		return wisdom;
	}
	
	public int d4Roll(int numDiceRolls) {
		return (rand.nextInt(4) + 1) * numDiceRolls;
	}
	
	public int d6Roll(int numDiceRolls) {
		return (rand.nextInt(6) + 1) * numDiceRolls;
	}
	
	public int d8Roll(int numDiceRolls) {
		return (rand.nextInt(8) + 1) * numDiceRolls;
	}
	
	public int d10Roll(int numDiceRolls) {
		return (rand.nextInt(10) + 1) * numDiceRolls;
	}
	
	public int d12Roll(int numDiceRolls) {
		return (rand.nextInt(12) + 1) * numDiceRolls;
	}
	
	public int d20Roll(int numDiceRolls) {
		return (rand.nextInt(20) + 1) * numDiceRolls;
	}
	
	public int d100Roll(int numDiceRolls) {
		return (rand.nextInt(100) + 1) * numDiceRolls;
	}
}
