/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopexamprefinal;

/**
 *
 * @author User
 */
public class Mage extends Character {
    int mana;

    public Mage(int mana,String name,int level, int health) {
        this.mana = mana;
        this.name = name;
        this.level = 1;
        this.health = health;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }
    
    @Override
    public void toAttact() {
        if (getWeapon() != null && mana > 0) {
            System.out.println("Mage cast spell. "  + getWeapon().getType() + " delling " + getWeapon().getDamage() + " damage ");
            mana -= 10;
        }else if(getWeapon() == null){
            System.out.println("Mage has no Wand");
        }
        else {
            System.out.println("Mana low, Can't cast a spell.");
        }
    }

    @Override
    public void toDeffend() {
        if (mana > 0) {
             System.out.println("Cast a Protected Barrier.");
        mana -= 5;
        }else{
            System.out.println("Mana low, Can't cast a Barrier.");
        }
       
    }

    @Override
    public String toString() {
        return "Mage{" + "mana=" + mana + '}' + super.toString();
    }
    
}
