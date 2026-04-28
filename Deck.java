import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
public class Deck
{
    ArrayList<Card> cards = new ArrayList<Card>();
    public Deck(){
        for (Card.Color c : Card.Color.values()){
            for (Card.Number n : Card.Number.values()){
                for (Card.Shape s : Card.Shape.values()){
                    for (Card.Fill f : Card.Fill.values()){
                        cards.add(new Card(n,c,s,f));
                    }
                }
            }
        }
    }

    public void shuffle(){
        Collections.shuffle(cards, new Random());
    }

    @Override
    public String toString(){
        String s = "";
        for (int i = 0; i < cards.size(); i++){
            s += cards.get(i) + "\t";
        }
        return s;
    }

    public boolean isEmpty(){
        return cards.isEmpty();
    }

    public Card getTopCard(){
        Card c;
        c = cards.removeFirst();
        return c;
    }
}