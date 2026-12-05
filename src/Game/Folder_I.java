package Game;

public class Folder_I extends Item {

	public Folder_I(String i) {

		super(i);

	}

	@Override
	public void read() {
//			for (Item it : Game.Inventory) {
//				if (it.getItem_name().equals("Folder_I")) {
		boolean Document_I = false;

		for (Item p : Game.Inventory) {
			if (p.getItem_name().equals("Document_I")) {
				Document_I = true;
				break;
			}
		}

		if (Document_I) {
			Game.print("You already have Document_I");
		} else {
			Game.Inventory.add(new Document_I("Document_I"));
		}

	}
}