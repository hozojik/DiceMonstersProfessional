package model.battle;

import model.KozinMonster;

public class BattleMonster {

	 private KozinMonster monster;

	 private int hp;
	 private int maxHp;
	 private int attack;

	 private boolean poison;
	 private boolean freeze;

	 private int missCount;
	    
	 public BattleMonster(KozinMonster monster,int maxHp,int attack) {
	    this.monster = monster;
	    this.maxHp = maxHp;
	    this.attack = attack;
	    this.hp = maxHp;
	 }
	 
	 public void damage(int damage) {
		 hp -= damage;
		 if(hp<0) {
			 hp = 0;
		 }
	 }
	 
	 public void heal(int amount) {
		    this.hp += amount;

		    if (this.hp > this.maxHp) {
		        this.hp = this.maxHp;
		    }
		}
	 
	 public boolean isDead() {
		 return hp <= 0;
	 }

	 public KozinMonster getMonster() {
		return monster;
	 }
	 
	 public void addMissCount() {
		 missCount++;
	 }
	 
	 public void resetMissCount() {
		 missCount = 0;
	 }

	 public int getHp() {
		 return hp;
	 }

	 public int getMaxHp() {
		 return maxHp;
	 }

	 public int getAttack() {
		 return attack;
	 }

	 public boolean isPoison() {
		 return poison;
	 }

	 public boolean isFreeze() {
		 return freeze;
	 }

	 public int getMissCount() {
		 return missCount;
	 }

	 public void setMonster(KozinMonster monster) {
		 this.monster = monster;
	 }

	 public void setHp(int hp) {
		 this.hp = hp;
	 }

	 public void setMaxHp(int maxHp) {
		 this.maxHp = maxHp;
	 }

	 public void setAttack(int attack) {
		 this.attack = attack;
	 }

	 public void setPoison(boolean poison) {
		 this.poison = poison;
	 }

	 public void setFreeze(boolean freeze) {
		 this.freeze = freeze;
	 }

	 public void setMissCount(int missCount) {
		 this.missCount = missCount;
	 }
}
