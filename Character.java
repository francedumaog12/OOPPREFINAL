/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopexamprefinal;

/**
 *
 * @author User
 */
abstract class Character {
     String name;
     int level;
     int health;
     Weapon weapon;

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public int getHealth() {
        return health;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLevel(int level) {
        this.level = 1;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    @Override
    public String toString() {
        return "Character{" + "name=" + name + ", level=" + level + ", health=" + health + ", weapon=" + weapon + '}';
    }
  
    public abstract void toAttact();
    
    public abstract void toDeffend();
}
