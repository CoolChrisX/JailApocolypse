package Game;

import javax.swing.JTextArea;

public class Alien_Soldier extends NPC {
    private String weapon;

    // Constructor with default stats
    public Alien_Soldier() {
        super("Alien Soldier", 150); // Calls NPC(name, health)
        this.weapon = "Laser Rifle";
    }

    // Overloaded constructor if you want custom names/health
    public Alien_Soldier(String name, int health) {
        super(name, health);
        this.weapon = "LaserRifle";
    }

    public String getWeapon() {
        return weapon;
    }

    @Override
    public int attack(JTextArea combatLog) {
        // Laser rifle deals higher damage (e.g., 15 to 25 damage)
        int damage = rand.nextInt(11) + 15; 
        combatLog.append(getName() + " fires its " + weapon + " at you for " + damage + " damage!\n");
        return damage;
    }
}