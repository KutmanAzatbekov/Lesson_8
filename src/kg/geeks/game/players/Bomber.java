package kg.geeks.game.players;

public class Bomber extends Hero{
    public Bomber(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.TNT);
    }

    @Override
    public int getHealth() {
            return super.getHealth();

    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {

     if (Bomber.this.getHealth() <= 0){
         boss.setHealth(boss.getHealth() - 100);
         System.out.println("Bomber dealt damage to the Boss" + 100 + "хр");
     }

    }
}
