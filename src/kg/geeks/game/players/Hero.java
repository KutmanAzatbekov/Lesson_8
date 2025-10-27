package kg.geeks.game.players;

public abstract class Hero extends GameEntity {
    private final SuperAbility ability;
    private int initialDamage;

    public Hero(String name, int health, int damage, SuperAbility ability) {
        super(name, health, damage);
        this.ability = ability;
        this.initialDamage = damage;
    }


    public int getInitialDamage() {
        return initialDamage;
    }

    public SuperAbility getAbility() {
        return ability;
    }

    public void attack(Boss boss) {
        boss.setHealth(boss.getHealth() - this.getDamage());
    }

    public abstract void applySuperPower(Boss boss, Hero[] heroes);
}
