package Game;

public class Pipe extends Item {

	
	public Pipe(String i) {
		super(i);
		

	}

	@Override
	public void use() {
		if(Game.CurrentRoom.getName().equals("Pipe")) {
			Room YourCell = Room.SaveRoom.get("Your Cell");
				if (YourCell.isLocked()) {
						YourCell.setLocked(false);
						Game.print("You broken out of your cell, find your way through the facility to escape.");
						Game.print("You can also use this item for combat as well.");
					}else 
						Game.print("You have already broken out the cell.");
		}else {
			Game.print("You need to use the pipe in order to leave your cell");
		}
	}
}
