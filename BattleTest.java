/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopexamprefinal;

/**
 *
 * @author User
 */
public class BattleTest {
    public static void main(String[] args) {
        Weapon sword = new Weapon(10,10,"SWORD");
        Warrior warrior = new Warrior(100,"France",0,100);
        warrior.setWeapon(sword);
        warrior.toAttact();
        warrior.toDeffend();
        System.out.println(warrior.toString());
        
        Weapon wand = new Weapon(20,10,"WAND");
        Mage mage = new Mage(100,"Candy",0,100);
        mage.setWeapon(wand);
        mage.toAttact();
        mage.toDeffend();
        System.out.println(mage.toString());
       
        
    }
}
