package Game;

import java.util.Random;
import javax.swing.JTextArea;
import javax.swing.JOptionPane;

public class NPC {
	private String name;
	private int health;
	protected Random rand = new Random();

	public NPC(String name, int health) {
		this.name = name;
		this.health = health;
		
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getHealth() {
		return health;
	}

	public void takeDamage(int damage) {
		this.health -= damage;
		if (this.health < 0) {
			this.health = 0;
		}
	}

	public boolean isAlive() {
		return this.health > 0;
	}

	public void say(String dialog) {
		Game.print(name + ": ");
		Game.print(dialog);
	}

	public void talk() {
		Game.print("You can't talk to" + name + ".");
	}

	public int getResponse(String[] input) {
		for (String i : input) {
			Game.print(i);

		}
		String Input = JOptionPane.showInputDialog(null, "Choose an option");
		return Integer.parseInt(Input);
	}

	public void give(Item name) {
		Game.print(this.name + "doesn't want the" + name);
	}

	public int attack(JTextArea combatLog) {
		int damage = rand.nextInt(11) + 5;
		combatLog.append(this.name + " attacks you for " + damage + " damage!\n");
		return damage;
	}
	public int attack() {
		return rand.nextInt(11) + 5;
	}
	
}
