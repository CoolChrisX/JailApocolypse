package Game;

public class FileCabinet extends Item {
	public boolean isLocked;
	public FileCabinet(String i) {
		super(i);
		isLocked = true;
	}
	@Override
	public void open() {
		if (!isLocked) {
			Game.print("The file cabinet was already unlocked.");
		} else {
			for (Item i : Game.Inventory) {
				if (i.getItem_name().equals("Lockpick")) {
					Game.CurrentRoom.setItem(new SecurityCardE("SecurityCard E"));
					Game.CurrentRoom.setItem(new Folder_I("Folder_I"));
					Game.print("You have discovered SecurityCard E and a folder labled, 'Folder I'");
					isLocked = false;
				}
			}
		}
	}
	
	public void close() {
		Game.print("Closed the File Cabinet");	
	}
}