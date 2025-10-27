package kg.geeks.game.players;

import kg.geeks.game.logic.RPG_Game;

public class Magic extends Hero{


    public Magic(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.BOOST);


    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
    int incvistDamage = 5;
    for (Hero hero : heroes) {
        if (hero.getHealth() > 0 && hero.getDamage() != 0) {
            int newDamage = hero.getDamage() + incvistDamage;
            hero.setDamage(newDamage);
        }
    }
    System.out.println("Magic " + this.getName() + " increase Damage of each heroes to " + incvistDamage );
    }
}
