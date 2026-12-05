package Game;

import java.io.File;
import javax.swing.*;
import java.awt.*;
import java.util.Random;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Game {
	private static int playerHealth = 100;
	private static Random rand = new Random();
	public static ArrayList<Item> Inventory = new ArrayList<>();
	static CoreSciFiTerminalGUI Display;

	private static boolean hasItem(String itemName) {
		for (Item i : Inventory) {
			if (i.getItem_name().equalsIgnoreCase(itemName)) {
				return true;
			}
		}
		return false;
	}

	public static void fight(NPC enemy) {
		// 1. Prevent attacking protected NPCs before opening the window
				if (enemy.getName().equals("Craft_Prisoner")) {
					print("You cannot attack this NPC.");
					return;
				}

				// 2. Check for weapons
				boolean hasLaserRifle = hasItem("LaserRifle");
				boolean hasPipe = hasItem("Pipe");

				if (!hasLaserRifle && !hasPipe) {
					print("You don't have a weapon! You need a LaserRifle or a Pipe to attack " + enemy.getName() + ".");
					return;
				}

				print("Combat started with " + enemy.getName() + "!");

				// 3. Create a modal window (pauses console until closed)
				JDialog combatDialog = new JDialog((Frame) null, "Combat: " + enemy.getName(), true);
				combatDialog.setSize(450, 320);
				combatDialog.setLayout(new BorderLayout(10, 10));
				combatDialog.setLocationRelativeTo(null);

				// Top Panel: Health Status
				JLabel statusLabel = new JLabel(
						"Your HP: " + playerHealth + "  |  " + enemy.getName() + " HP: " + enemy.getHealth(),
						SwingConstants.CENTER);
				statusLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
				statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

				// Center Panel: Scrollable Combat Log
				JTextArea combatLog = new JTextArea();
				combatLog.setEditable(false);
				combatLog.setLineWrap(true);
				combatLog.setWrapStyleWord(true);
				combatLog.append("Combat started with " + enemy.getName() + "!\n");
				JScrollPane scrollPane = new JScrollPane(combatLog);

				// Bottom Panel: Clickable Attack Button
				JButton attackButton = new JButton("Attack with " + (hasLaserRifle ? "LaserRifle" : "Pipe"));
				attackButton.setFont(new Font("SansSerif", Font.BOLD, 14));

				// 4. Button Click Action
				attackButton.addActionListener(e -> {
					if (playerHealth > 0 && enemy.isAlive()) {
						int playerDamage = 0;

						if (hasLaserRifle) {
							playerDamage = rand.nextInt(16) + 20; // 20 to 35
							combatLog.append("\nYou fire your LaserRifle! ");
						} else if (hasPipe) {
							playerDamage = rand.nextInt(11) + 10; // 10 to 20
							combatLog.append("\nYou swing your Pipe! ");
						}

						enemy.takeDamage(playerDamage);
						combatLog.append("You hit " + enemy.getName() + " for " + playerDamage + " damage!\n");

						// Check if NPC was defeated
						if (!enemy.isAlive()) {
							statusLabel.setText("Your HP: " + playerHealth + "  |  " + enemy.getName() + " HP: 0");
							combatLog.append("\nYou defeated " + enemy.getName() + "!");
							print("You defeated " + enemy.getName() + "!");
							attackButton.setEnabled(false);
							return;
						}

						// NPC attacks back and logs directly to the same window pane
						int npcDamage = enemy.attack(combatLog);
						playerHealth -= npcDamage;
						if (playerHealth < 0) {
							playerHealth = 0;
						}

						// Update HP display
						statusLabel
								.setText("Your HP: " + playerHealth + "  |  " + enemy.getName() + " HP: " + enemy.getHealth());

						// Check if player was defeated
						if (playerHealth <= 0) {
							combatLog.append("\nYou have been defeated! Game Over.");
							print("You have been defeated! Game Over.");
							attackButton.setEnabled(false);
						}

						// Auto-scroll to the bottom of the log as new lines appear
						combatLog.setCaretPosition(combatLog.getDocument().getLength());
					}
				});

				// Assemble and display the window
				combatDialog.add(statusLabel, BorderLayout.NORTH);
				combatDialog.add(scrollPane, BorderLayout.CENTER);
				combatDialog.add(attackButton, BorderLayout.SOUTH);
				combatDialog.setVisible(true);
			}
	
	public static void takeItem(String itemName) {
		Item item = CurrentRoom.getItem(itemName);
		if (World.Weight.get(itemName).equals("Heavy")) {
			print("You cannot carry this item,"+itemName);
		} else {
			if ((item != null) && (item.getItem_name().equals(itemName))) {
				Inventory.add(item);
				CurrentRoom.removeItem(itemName);
				print("You have acquired a new item!");
			} else
				print("This item doesn't exist in this room");
		}
	}

	public static void print(Object obj) {
		Display.print(obj.toString());
	}

	public static HashMap<String, String> rooms = new HashMap<>();

	public static void Loadrooms() {
		try {
			Scanner fileScan = new Scanner(new File("Room_Description.txt"));
			String r_name = "";
			String r_desc = "";

			while (fileScan.hasNextLine()) {
				String line = fileScan.nextLine();
				if (!line.equals("#")) {
					if (r_name.equals("")) {
						r_name = line;
					} else {
						r_desc += line;
					}
				} else {
					rooms.put(r_name, r_desc);
					r_name = "";
					r_desc = "";
				}
			}
			for (String s : rooms.keySet())
				fileScan.close();
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	public static void SaveFile() {
		try {
			File saveFile = new File("save0.sav");
			saveFile.createNewFile();

			ObjectOutputStream outStream = new ObjectOutputStream(new FileOutputStream(saveFile));

			outStream.writeObject(CurrentRoom);
			outStream.writeObject(Room.SaveRoom);
			outStream.writeObject(Inventory);
			outStream.close();
		} catch (Exception ex) {
			ex.printStackTrace();
		}

	}

	public static void LoadSaveFile() {
		try {
			File SaveFile = new File("save0.sav");

			ObjectInputStream InputStream = new ObjectInputStream(new FileInputStream(SaveFile));
			CurrentRoom = (Room) InputStream.readObject();
			Room.SaveRoom = (HashMap<String, Room>) InputStream.readObject();
			Inventory = (ArrayList<Item>) InputStream.readObject();
			InputStream.close();
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	public static Room CurrentRoom;

	public static void move(String dir) {
		if (dir.equals("up")) {
			if (CurrentRoom.getExit(4) == null)
				print("You cannot go in this direction");
			else if (CurrentRoom.getExit(4).isLocked())
				print("This area is locked!");
			else {
				CurrentRoom = CurrentRoom.getExit(4);
			}
		} else if (dir.equals("down")) {
			if (CurrentRoom.getExit(5) == null)
				print("You cannot go in this direction");
			else if (CurrentRoom.getExit(5).isLocked())
				print("This area is locked!");
			else {
				CurrentRoom = CurrentRoom.getExit(5);
			}
		} else if (dir.equals("west")) {
			if (CurrentRoom.getExit(1) == null)
				print("You cannot go in this direction");
			else if (CurrentRoom.getExit(1).isLocked())
				print("The area is locked!");
			else {
				CurrentRoom = CurrentRoom.getExit(1);
			}
		} else if (dir.equals("east")) {
			if (CurrentRoom.getExit(0) == null)
				print("You cannot go in this direction");
			else if (CurrentRoom.getExit(0).isLocked())
				print("This area is locked!");
			else {
				CurrentRoom = CurrentRoom.getExit(0);
			}
		} else if (dir.equals("north")) {
			if (CurrentRoom.getExit(2) == null)
				print("You cannot go in this direction");
			else if (CurrentRoom.getExit(2).isLocked())
				print("This area is locked!");
			else {
				CurrentRoom = CurrentRoom.getExit(2);
			}
		} else if (dir.equals("south")) {
			if (CurrentRoom.getExit(3) == null)
				print("You cannot go in this direction");
			else if (CurrentRoom.getExit(3).isLocked())
				print("This area is locked!");
			else {
				CurrentRoom = CurrentRoom.getExit(3);
			}
		} else {
			print("This isn't a direction you can go");
		}
	}

	public static void main(String[] args) {
		Loadrooms();
		CurrentRoom = World.buildWorld();
		try {
			UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
		} catch (Exception ignored) {
		}
		Display = new CoreSciFiTerminalGUI();
		Display.setVisible(true);
		print(CurrentRoom);
//        SwingUtilities.invokeLater(() -> {
//           
//        });
	}

	public static void runGameGUI(String direction) {
		String[] commands = direction.split(" ");
		String command = commands[0];

		switch (command) {
		case "go":
			if (CurrentRoom.locked) {
				print("Locked!");
			} else {
				move(commands[1]);
				print(CurrentRoom);
			}
			break;
		case "save":
			SaveFile();
			print("Game is saved");
			break;
		case "load":
			LoadSaveFile();
			print("Game uploaded");
			break;
		case "exit":
			print("Farewell");
		case "take":
			takeItem(commands[1]);
			break;
		case "i":
			for (Item i : Inventory) {
				print(i);
			}
			break;
		case "open":
			if (CurrentRoom.getItem(commands[1]) == null) {
				for (Item i : Inventory) {
					if (commands[1].equals(i.getItem_name())) {
						i.open();
					}
				}

			} else {
				CurrentRoom.getItem(commands[1]).open();
			}
			break;
		case "close":
			if (CurrentRoom.getItem(commands[1]) == null) {
				for (Item i : Inventory) {
					if (commands[1].equals(i.getItem_name())) {
						i.close();
					}
				}
			} else {
				CurrentRoom.getItem(commands[1]).close();
			}
			break;
		case "read":
			if (CurrentRoom.getItem(commands[1]) == null) {
				for (Item i : Inventory) {
					if (commands[1].equals(i.getItem_name())) {
						i.read();
					}
				}
			} else {
				CurrentRoom.getItem(commands[1]).read();
			}
			break;
		case "use":
			for (Item i : Inventory) {
				if (commands[1].equals(i.getItem_name())) {
					i.use();
				} else {
					print("Cannot use this item");
				}
			}
		case "attack":
			if (CurrentRoom.getNPC() != null) {
				fight(CurrentRoom.getNPC());
			} else {
				print("You have eliminated all threats in this area");
			}
		case "talk":
			if (CurrentRoom.getNPC() != null) {
				CurrentRoom.getNPC().talk();
			} else {
				print("Cannot talk to this NPC");
			}
			break;
		case "give":
			if (CurrentRoom.getNPC() != null) {
				Iterator<Item> iter = Inventory.iterator();
				while (iter.hasNext()) {
					Item i = iter.next();
					if (commands[2].equals(i.getItem_name())) {
						CurrentRoom.getNPC().give(i);
						iter.remove();

					}
				}
			} else {
				print("Cannot give item to NPC");

			}
		case "scan":
			CurrentRoom.scanItem();
			break;
		default:
			print("That is not a valid move");
		}
	}
}
