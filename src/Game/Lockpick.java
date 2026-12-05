package Game;

public class Lockpick extends Item{

	public Lockpick(String i) {
		super(i);
	}
	@Override
	public void use() {
		if(Game.CurrentRoom.getName().equals("Block_C")) {
			Room Block_C = Room.SaveRoom.get("Block_C");
			if (Block_C.isLocked()) {
				Block_C.setLocked(false);
				Game.print("You unlocked the file cabinet");
			}else 
				Game.print("You have already unlocked the cabinet");
		} else
			Game.print("Need another material to unlock the file cabinet");
		
	}
}