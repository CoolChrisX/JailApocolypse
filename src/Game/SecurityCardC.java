package Game;

public class SecurityCardC extends Item{
	
	
	public SecurityCardC(String i) {
		super(i);
	}
	@Override
	public void use() {
		if(Game.CurrentRoom.getName().equals("SecurityCard C")) {
			Room Block_C = Room.SaveRoom.get("Block_C");
				if (Block_C.isLocked()) {
						Block_C.setLocked(false);
						Game.print("You haved gained acess to detention center, Block C");
					}else 
						Game.print("Access has already been granted.");
				} else
					Game.print("You need SecurityCard C to access this room");
				
			}
	}
