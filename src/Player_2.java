public class Player_2 extends Player_1 {

    private int health;
    private boolean armour;


    public Player_2(String name, String weapon, int health, boolean armour) {
        super(name, weapon, health);
        this.health = health;
        this.armour = armour;
    }

    @Override
    public void damagedByGun1() {
        if (armour) {
            this.health -= 10;
            if (this.health <= 0) this.health = 0;
            System.out.println("Armour is ON. Got hit by Gun-1. Health is Reduced by 10." + " New Heath is " + this.health);
        }

        if (!armour) {
            this.health -= 30;
            if (this.health <= 0) this.health = 0;
            System.out.println("Armour is OFF. Got hit by Gun-1. Health is Reduced by 30." + " New Health is " + this.health);
        }

        if (this.health == 0) {
            System.out.println(getName() + " Player Die");
        }
    }

    @Override
    public void damagedByGun2() {

        if (armour) {
            this.health -= 20;
            if (this.health <= 0) this.health = 0;
            System.out.println("Armour is ON. Got hit by Gun-2. Health is Reduced by 20." + " New Heath is " + this.health);
        }

        if (!armour) {
            this.health -= 40;
            if (this.health <= 0) this.health = 0;
            System.out.println("Armour is OFF. Got hit by Gun-2. Health is Reduced by 40." + " New Health is " + this.health);
        }

        if (this.health == 0) {
            System.out.println(getName() + " Player Die");
        }
    }

    @Override
    public void heal() {
        if (this.health <= 0) System.out.println(getName() + " Player Dead");
        else {
            this.health += 50;
            System.out.println("Health after Heal(+50) : " + this.health);
        }
    }
}
