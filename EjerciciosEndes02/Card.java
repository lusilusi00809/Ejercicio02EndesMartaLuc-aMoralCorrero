package EjerciciosEndes02;


public class Card {

	public String suit;
	public String value;
	
	//esto forma un contructor
	public Card (String suit, String value) {
		this.suit = suit;
		this.value = value;
	}
	
	//toString()
	public String toString () {
		return (this.suit+"-"+this.value);
	}
}