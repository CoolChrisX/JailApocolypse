package Game;
import java.util.Random;
public class Danger_I_Prisoner extends NPC{
	private Random rand = new Random();
	public Danger_I_Prisoner() {
		super("Danger I Prisoner", 80);
	}  
	@Override
	public int attack() {
        int damage = rand.nextInt(11) + 10; 
        Game.print(getName() + " lunges at you and deals " + damage + " damage!");
        return damage;
    }
}