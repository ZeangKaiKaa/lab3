package card.type;

import card.base.UnitCard;
import player.Player;

//You CAN modify the first line
public class DebuffUnitCard extends UnitCard {	
	private int debuffPower;
	public DebuffUnitCard(String name, String flavorText, int bloodCost, int power, int health, int debuffPower) {
		super(name, flavorText, bloodCost, power, health);
		setDebuffPower(debuffPower);
	}	
	public int attackUnit(UnitCard unitCard){
		int healthbefore = unitCard.getHealth();
		unitCard.setHealth(unitCard.getHealth()-this.getPower());
		unitCard.setPower(unitCard.getPower()-this.getDebuffPower());
		return Math.min(getPower(),healthbefore);
	}

	public int getDebuffPower() {
		return debuffPower;
	}

	public void setDebuffPower(int debuffPower) {
		this.debuffPower = Math.max(debuffPower,0);
	}
}
