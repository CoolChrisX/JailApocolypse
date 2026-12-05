package Game;

import javax.swing.JOptionPane;

public class Crafty_Prisoner extends NPC {
	private int ConvoNumber;

	public Crafty_Prisoner() {
		super("Crafty_Prisoner", 100);
	}

	@Override
	public void talk() {
		if (ConvoNumber == 0) {
			convo0();
		} else if (ConvoNumber == 1) {
			convo1();
		}
	}

	public void convo0() {
		String[] responses = { "Tell me how to escape this facility" };
		int option = getResponse(responses);
		switch (option) {
		case 1:
			say("1) How about you piss off?");
			ConvoNumber = 1;
			break;
		case 2:
			say("2) Heres a security card to get to the security room, I snagged it from a dead officer");
			ConvoNumber = 2;
			break;
		case 3:
			say("3) Its dangerous for little guys like you to be walking around here");
			ConvoNumber = 3;
			break;
		default:
			say("I'll give you information, but for a price");
		}
	}

	public void convo1() {
		String[] responses = { "I am here for more information" };
		int option = getResponse(responses);
		switch (option) {
		case 1:
			say("1) Why are you so damn greedy?");
			ConvoNumber = 1;
			break;
		case 2:
			say("2) Rumor has it that this invasion is happening across the world right now.\n"
					+ " we don't know how or why this is happening or who they are but I hear\n"
					+ "its unknown alien species from far away. Crazy how this time time and age\n"
					+ "I can finally meet one");
			ConvoNumber = 2;
			break;
		case 3:
			say("3) No items worth my time, no information");
			ConvoNumber = 3;
			break;
		default:
			say("Thanks for the donation");
		}
	}

	@Override
	public void give(Item name) {
		for (Item i : Game.Inventory) {
			Game.print(i);
		}

		String Input = JOptionPane.showInputDialog(null,
				"Choose an item to give to the Crafty_Prisoner (Give number of the item): ");
		int IH = Integer.parseInt(Input);
		Game.Inventory.remove(IH - 1);
	
		Item SecurityCardA = new SecurityCardA("SecurityCard A");
		Game.Inventory.add(SecurityCardA);
	}
}
