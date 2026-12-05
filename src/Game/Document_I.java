package Game;

public class Document_I extends Item {
	public Document_I(String i) {
		super(i);
	}

	public void read() {
		for (Item it : Game.Inventory) {
			if (it.getItem_name().equals("Document_I")) {
				Game.print("After spending 20 years in the Armed Force AFU gone rogue targeting allied soliders\n"
						+ "Solider was contained and sentence 40 years in the High Containment Reconstrutive Facility, HCRF.\n"
						+ "Solider is classified as a threat level III, must be contained and isolated at all times.\n"
						+ "If prisoner escaped containment cell, permission granted to use lethal measures to eliminate the threat.\n"
						+ "All soliders must keep high level surveilance over this prisoner\n"
						+ "You want to escape, but you are locked in your cell, you need to find soemthing to get you out"
						+ "This prisoner will not have any human interaction within the cell\n"
						+ "Execute orders from the Captain Division I");
			} else {
				Game.print("Cannot read this document");
			}
		}
	}
}