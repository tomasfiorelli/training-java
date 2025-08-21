import java.util.Objects;

public class Character {
    String name;
    int health;
    Equipment equipment;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public Equipment getEquipment() {
        return equipment;
    }

    public void setEquipment(Equipment equipment) {
        this.equipment = equipment;
    }

    public void attack(Character target) {
        System.out.println(getName() + " attacked " + target.getName());
        if (Objects.equals(getEquipment().getType(), "Attack")) {
            target.takeDamage(getEquipment().getPower());
        }
        else {
            target.takeDamage(1);
        }
    }

    public void takeDamage(int damage) {
        System.out.print(getName() + " [" + getHealth() + "] -> ");
        if (Objects.equals(getEquipment().getType(), "Defense")) {
            setHealth(getHealth() - (Math.max(0, damage - getEquipment().getPower())));
        }
        else {
            setHealth(getHealth() - damage);
        }
        System.out.println(getName() + " [" + getHealth() + "]");
    }

    public void showInfo() {
        System.out.println("Name: " + getName());
        System.out.println("Health: " + getHealth());
        System.out.println("Equipment: " + getEquipment().getName() + " [" + getEquipment().getPower() + "]\n");
    }
}
