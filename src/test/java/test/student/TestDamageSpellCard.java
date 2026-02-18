package test.student;


import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;

import card.base.SpellCard;
import card.type.DamageSpellCard;
import card.type.NormalUnitCard;
import org.junit.jupiter.api.Test;

public class TestDamageSpellCard {
	NormalUnitCard unit;

	DamageSpellCard spell0 = new DamageSpellCard("DSpell0" , "-1" , 1,true,1);
	DamageSpellCard spell1 = new DamageSpellCard("DSpell1" , "-1" , 1,true,1);
	DamageSpellCard spell2 = new DamageSpellCard("DSpell2" , "-2" , 1,true,2);
	DamageSpellCard spell3 = new DamageSpellCard("DSpell3" , "-3" , 2,false,3);
	DamageSpellCard spellN = new DamageSpellCard("DSpellN" , "XX" , -2,false, -1);
	
	@BeforeEach
	public void setUp() {
		unit = new NormalUnitCard("Tanky Unit" , "I'm a tanky unit" , 0 , 2 , 10);
	}

	@Test
	void testConstructor(){
		assertEquals("DSpellN", spellN.getName());
		assertEquals("XX", spellN.getFlavorText());
		assertEquals(0,spellN.getBloodCost());
		assertEquals(false, spellN.isBurstSpeed());
		assertEquals(0, spellN.getDamage());
	}

	@Test
	void testsetDamge(){
		spell0.setDamage(-2);
		assertEquals(1, spell0.getDamage());
	}

	@Test
	void testCastSpell(){
		int healthbefore1 = unit.getHealth();
		spell0.castSpell(unit);
		assertEquals(unit.getHealth(), Math.max(0,healthbefore1-spell0.getDamage()));
		int healthbefore2 = unit.getHealth();
		spell1.castSpell(unit);
		assertEquals(unit.getHealth(), Math.max(0,healthbefore2-spell1.getDamage()));
		int healthbefore3 = unit.getHealth();
		spell2.castSpell(unit);
		assertEquals(unit.getHealth(), Math.max(0,healthbefore3-spell2.getDamage()));
	}
	//Fill Code Here!!!
	// 1.testConstructor
	// 2. testSetDamage
	// 3.testCastSpell
}


