package Game;

public class SecurityCardE extends Item{

	public SecurityCardE(String i) {
		super(i);
	}
	@Override
	public void use() {
		if(Game.CurrentRoom.getName().equals("SecurityCardE")) {
			Room SecurityRoom= Room.SaveRoom.get("Security_Room");
				if (SecurityRoom.isLocked()) {
						SecurityRoom.setLocked(false);
						Game.print("You have the ability to leave the prison facility");
					}else 
						Game.print("Access has already been granted.");
				} else
					Game.print("You need SecurityCardE to exit the facility");
				
			}
	}
