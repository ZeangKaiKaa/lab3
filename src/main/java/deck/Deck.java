package deck;


import java.util.Arrays;

import card.base.Card;


public class Deck {
	// TODO: constructor
	private String name;
	private int deckSize;
	private Card[] deckList;

	public Deck(String name, Card[] deckList) {
		this.name = name;
        this.deckList = deckList;
		this.deckSize = deckList.length;
    }

	//You CAN modify the first line
		public int insertCard(Card card) throws InsertCardFailedException{
			int count = 0;
			for (Card cards : this.deckList) {
				if (cards == card){
					count++;
				}
			}
			if(count >= 4) 
				throw new InsertCardFailedException("You can only put 4 of the same cards into the deck");
			Card[] newArray = Arrays.copyOf(this.deckList, this.deckSize+1);
			newArray[this.deckSize] = card;
			this.deckList = newArray;
			this.deckSize++;
			return this.deckSize;
			//FILL CODE HERE
			//You can use Arrays.copyOf(Original Array, New Length) to create new arrays with bigger size
			//Must return new deckSize

		}

		//You CAN modify the first line
		public Card removeCard(int slotNumber) throws RemoveCardFailedException {
			if (this.deckList.length <= slotNumber) {
				throw new RemoveCardFailedException("Number you insert exceed deck size");
			}		
			if (this.deckList[slotNumber] == null) {
				throw new RemoveCardFailedException("There is no card in that slot");
			}
			Card removedCard = this.deckList[slotNumber];
			for (int i = slotNumber; i < this.deckList.length -1; i++){
				this.deckList[i] = this.deckList[i+1];
			}
			this.deckList = Arrays.copyOf(this.deckList, this.deckList.length-1);
			this.deckSize--;
			return removedCard;
			//FILL CODE HERE
			//You can use Arrays.copyOf(Original Array, New Length) to create new arrays with bigger size (Added slot is empty)
			//Once card is removed, other card down the list must rearrange to the empty slot
			//Must return card that was removed
		}

	@Override
	public String toString() {
		return new StringBuilder()
				.append("{").append(this.getName()).append("}")
				.append("(").append(this.getDeckSize()).append(" deck size)")
				.toString();
	}

	/* GETTERS & SETTERS */
	public Card[] getDeckList() {
		return deckList;
	}

	public String getName() {
		return name;
	}

	public int getDeckSize() {
		return deckSize;
	}

	public void setDeckSize(int deckSize) {
		this.deckSize = deckSize;
	}
}
