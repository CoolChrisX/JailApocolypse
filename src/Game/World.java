package Game;

import java.util.HashMap;

public class World {
	static HashMap<String, String> Weight=new HashMap<>();
	public static HashMap<Room, String> Rooms=new HashMap<>();
	public static void main(String[] args){
		
	}

	public static Room buildWorld() {
		Room YourCell=new Room("Your Cell", true);
		Room Cafeteria=new Room("Cafeteria", false);
		Room Yard=new Room("Yard", true);
		Room Block_C=new Room("Block C", true);
		Room Block_D=new Room("Block D", true);
		Room Security_Room=new Room("Security Room", true);
		Room Exit=new Room ("Exit", true);
		Rooms.put((YourCell), "YourCell");
		Rooms.put((Cafeteria), "Cafeteria");
		Rooms.put((Yard), "Yard");
		Rooms.put((Block_D), "Block D");
		Rooms.put((Block_C), "Block C");
		Rooms.put((Security_Room), "Block C");
		Rooms.put((Exit), "Exit");
		YourCell.addExit(Cafeteria, 4); //4=up
		Cafeteria.addExit(Yard, 4); //4=up
		Cafeteria.addExit(Block_D, 1); //1=west
		Cafeteria.addExit(YourCell, 3); //3=south
		Yard.addExit(Block_C, 1); //1=west
		Yard.addExit(Cafeteria, 3); //3=south
		Block_C.addExit(Yard, 0); //0=east
		Block_C.addExit(Block_D, 3); //3=south
		Block_D.addExit(Block_C, 4); //4=up
		Block_D.addExit(Cafeteria, 0); //0=east
		Block_D.addExit(Security_Room, 3);//3=south
		Security_Room.addExit(Exit, 0); //0=east
		Item Pipe=new Pipe("Pipe");
		Item LaserRifle=new LaserRifle("LaserRifle");
		Item SecurityCardD=new SecurityCardD("SecurityCard D");
		Item RifleAmmo=new RifleAmmo("RifleAmmo");
		Item Lockpick=new Lockpick("Lockpick");
		Item SecurityCardC=new SecurityCardC("SecurityCard C");
		Item Folder_I=new Folder_I("Folder_I");
		Item Document_I=new Document_I("Document_I");
		NPC Crafty_Prisoner=new Crafty_Prisoner();
		NPC Danger_I_Prisoner=new Danger_I_Prisoner();
		NPC Danger_II_Prisoner=new Danger_I_Prisoner();
		
		Block_D.setNPC(Danger_I_Prisoner);
		Block_C.setNPC(Danger_II_Prisoner);
		Block_C.setNPC(Crafty_Prisoner);
		YourCell.setItem(Pipe);
		Cafeteria.setItem(LaserRifle);
		Yard.setItem(RifleAmmo);
		Cafeteria.setItem(SecurityCardD);
		Block_C.setItem(Lockpick);
		Block_D.setItem(SecurityCardC);
		Weight.put("SecurityCard E", "Light");
		Weight.put("Pipe", "Light");
		Weight.put("LaserRifle","Light");
		Weight.put("Rifle Ammo", "Light");
		Weight.put("Secuirty Card C","Light");
		Weight.put("Security Card A","Light");
		Weight.put("Secuirty Card D","Light");
		Weight.put("Lockpick", "Light");
		return YourCell;
	}
}
