/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopexamprefinal;

/**
 *
 * @author User
 */
public class Warrior extends Character {
    int armor_strength;
    
    public Warrior(int armor_strength,String name,int level, int health) {
        this.armor_strength = armor_strength;
        this.name = name;
        this.level = 1;
        this.health = health;
        
    }

    public int getArmor_strength() {
        return armor_strength;
    }

    public void setArmor_strength(int armor_strength) {
        this.armor_strength = armor_strength;
    }

    @Override
    public void toAttact() {
        if (getWeapon() != null) {
            System.out.println("Warrior attack with " + getWeapon().getType() + " delling " + getWeapon().getDamage() + " damage ");
        }else{
            System.out.println("Warrior has no Weapon for Battle");
        }
    }

    @Override
    public void toDeffend() {
        System.out.println("Warrior Deffend with your might."); 
    }

    @Override
    public String toString() {
        return "Warrior{" + "armor_strength=" + armor_strength + '}' + super.toString();
    }
    
}
