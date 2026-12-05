package Game;

public class SecurityCardD extends Item{

	public SecurityCardD(String i) {
		super(i);
	}
	@Override
	public void use() {
		if(Game.CurrentRoom.getName().equals("SecurityCardD")) {
			Room Block_D = Room.SaveRoom.get("Block_D");
				if (Block_D.isLocked()) {
						Block_D.setLocked(false);
						Game.print("You haved gained acess to detention center, Block D");
					}else 
						Game.print("Access has already been granted.");
				} else
					Game.print("You need SecurityCard D to access this room");
				
			}
	}
