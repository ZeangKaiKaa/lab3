package card.type;

import card.base.UnitCard;
import player.Player;

//You CAN modify the first line
public class LeaderUnitCard extends UnitCard {
	private int buffPower;
	private int buffHealth;
	public LeaderUnitCard(String name, String flavorText, int bloodCost, int power, int health, int buffPower, int buffHealth) {
		super(name, flavorText, bloodCost, power, health);
		setBuffHealth(buffHealth);
		setBuffPower(buffPower);
	}

	public int attackUnit(UnitCard unitCard) {
		int healthbefore = unitCard.getHealth();
		unitCard.setHealth(unitCard.getHealth()-this.getPower());
		return Math.min(getPower(),healthbefore);
	}

	public void setBuffHealth(int buffHealth) {
		this.buffHealth = Math.max(0,buffHealth);
	}

	public void setBuffPower(int buffPower) {
		this.buffPower = Math.max(0,buffPower);
	}

	public int getBuffHealth() {
		return buffHealth;
	}

	public int getBuffPower() {
		return buffPower;
	}

	public void buffUnit(UnitCard[] alliesCard){
		for(UnitCard cards : alliesCard){
			if(cards != null){
				cards.setHealth(cards.getHealth()+buffHealth);
				cards.setPower(cards.getPower()+buffPower);
			}
		}
	}
	@Override
	public String toString() {
		return super.getName() + " (POW: " + super.getPower() + ", HP: " + super.getHealth() + 
				" | POW Inc: "+ this.getBuffPower() + ", HP Inc: " + this.getBuffHealth() + ")";
	}

}