package Game;
import java.util.Random;
public class Danger_II_Prisoner extends NPC{
	private Random rand = new Random();
	public Danger_II_Prisoner() {
		super("Danger II Prisoner", 150);
	}  
	@Override
	public int attack() {
        int damage = rand.nextInt(11) + 10; 
        Game.print(getName() + " lunges at you and deals " + damage + " damage!");
        return damage;
    }
}