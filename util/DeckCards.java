package java.util;


import java.util.ArrayList;

import EjerciciosEndes02.Card;

public class DeckCards {

	public static void main(String[] args) {

		//le da nomre a los palos y los valores de las cartas
		String[] suits = { "Spades", "Diamonds", "Club", "Heart" };
		String[] values = { "Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King" };

		//crea el mazo
		ArrayList<Card> deck = new ArrayList<Card>();

		// crea las 52 cartas
		for (int i = 0; i < suits.length; i++) {
			for (int j = 0; j < values.length; j++) {
				Card card = new Card(suits[i], values[j]);
				deck.add(card);
			}
		}

		//mezcla la baraja
		for (int i = 0; i < deck.size(); i++) {
			int j = (int) Math.floor(Math.random() * i);
			Card tmp = deck.get(i);
			deck.set(i, deck.get(j));
			deck.set(j, tmp);
		}

		//muestra las 5 cartas
		for (int i = 0; i < 5; i++) {
			System.out.println(deck.get(i));
		}
	}
}