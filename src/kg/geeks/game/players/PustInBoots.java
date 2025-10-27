package kg.geeks.game.players;

import kg.geeks.game.logic.RPG_Game;

public class PustInBoots extends Hero{
    private final int oldHealth;
    private boolean live = true;
    public PustInBoots(String name, int health, int damage, int oldHealth) {
        super(name, health, damage, SuperAbility.ROBBERY);
        this.oldHealth = health;
    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        if (this.getHealth() == 0 && live) {
            boolean r = RPG_Game.random.nextBoolean();
            if (r) {
                this.setHealth(oldHealth);
                System.out.println("Puss in boots get a new live!");
                live = false;
            }
        }

    }


}
