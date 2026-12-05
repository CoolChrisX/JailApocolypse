package Game;

public class RifleAmmo extends Item {
	public RifleAmmo(String i) {
		super(i);
	}

	@Override
	public void use() {
		if (Game.CurrentRoom.getName().equals("Rifle Ammo")) {
			Room Yard = Room.SaveRoom.get("Yard");
			Game.print("+50 Rifle Ammo");
		} else
			Game.print("Not correct ammo type");
	}
}
