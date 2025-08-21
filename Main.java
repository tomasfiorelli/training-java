public class Main {
    public static void main(String[] args) {
        Character hero = new Character();
        Character monster = new Character();

        Equipment hero_sword = new Equipment();
        Equipment monster_shield = new Equipment();

        hero_sword.setName("Excalibur");
        hero_sword.setType("Attack");
        hero_sword.setPower(25);

        hero.setName("Arthur");
        hero.setHealth(50);
        hero.setEquipment(hero_sword);

        monster_shield.setName("Iron Shield");
        monster_shield.setType("Defense");
        monster_shield.setPower(10);

        monster.setName("Goblin");
        monster.setHealth(30);
        monster.setEquipment(monster_shield);

        hero.showInfo();
        monster.showInfo();

        hero.attack(monster);

        monster.attack(hero);
        monster.attack(hero);
        monster.attack(hero);
        monster.attack(hero);
        monster.attack(hero);
        monster.attack(hero);
        monster.attack(hero);
        monster.attack(hero);

        hero.attack(monster);
    }
}
