//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int initialHealth = 100;

        Player_1 player1 = new Player_1("Abhay","Sword",initialHealth);
        System.out.println("Name :" + player1.getName());
        System.out.println("Weapon :" + player1.getWeapon());
        System.out.println("Health :" + player1.getHealth());

        player1.damagedByGun1();
        player1.damagedByGun2();
        player1.damagedByGun2();
        player1.heal();


        Player_2 player2 = new Player_2("Rahul","Machine Gun", initialHealth, true );
        player2.damagedByGun2();
        player2.damagedByGun1();
        player2.heal();
    }
}