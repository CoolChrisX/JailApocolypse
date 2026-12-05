package Game;

public class SecurityCardA extends Item{

	public SecurityCardA(String i) {
		super(i);
	}
	@Override
	public void use() {
		if(Game.CurrentRoom.getName().equals("SecurityCard A")) {
			Room Block_C = Room.SaveRoom.get("Block_C");
				if (Block_C.isLocked()) {
						Block_C.setLocked(false);
						Game.print("You haved gained acess to main security room.");
					}else 
						Game.print("Access has already been granted.");
				} else
					Game.print("You need SecurityCard A to access the main security room");
				
			}
	}
