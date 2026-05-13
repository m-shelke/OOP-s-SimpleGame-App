public class Player_1 {

    private String name;
    private String weapon;
    private int health;

    public Player_1(String name, String weapon, int health) {
        this.name = name;
        this.weapon = weapon;
        this.health = health;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getWeapon() {
        return weapon;
    }

    public void setWeapon(String weapon) {
        this.weapon = weapon;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void damagedByGun1(){
        this.health -= 30;
        if (this.health <= 0){
            this.health = 0;
        }

        System.out.println("Got hit by Gun-1. Health is Reduced by 30 " + " new Health is " + this.health);

        if (this.health == 0){
            System.out.println(getName() + " Player Die");
        }
    }

    public void damagedByGun2(){
        this.health -= 40;
        if (this.health <= 0){
            this.health = 0;
        }

        System.out.println("Got hit by Gun-2. Health is Reduced by 40 " + " new Health is " + this.health);

        if (this.health == 0){
            System.out.println(getName() + " Player Die");
        }
    }

    public void heal(){
        if (this.health <= 0) System.out.println(getName() + " Player Dead. Heal is Not Possible");
        else {
            this.health += 50;
            System.out.println("Health after Heal (+50) : " + this.health);
        }
    }
}
