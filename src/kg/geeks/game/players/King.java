package kg.geeks.game.players;

import kg.geeks.game.logic.RPG_Game;

public class King extends Hero{
    public King(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.SUMMONED_SAITAMA);
    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
       int n = RPG_Game.random.nextInt(10);
       if (n == 0){
           System.out.println("King summoned Saitama, and he kill the Boss");
           boss.setHealth(0);
       }
    }
}
