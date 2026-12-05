package Game;

public class LaserRifle extends Item {
	public LaserRifle(String i) {
		super(i);
	}

	@Override
	public void use() {
		if (Game.CurrentRoom.getName().equals("LaserRifle")) {
			Room Cafeteria = Room.SaveRoom.get("LaserRifle");
			Game.print("Accquired Laser Rifle");
		} else
			Game.print("No attack weapon accquired");
	}
}
