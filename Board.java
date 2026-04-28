import java.util.ArrayList;
public class Board{
    ArrayList<ArrayList<BoardSquare>> board;
    Deck deck;
    public Board(Deck d){
        deck = d;
        deck.shuffle();
        board = new ArrayList<ArrayList<BoardSquare>>();
        for (int i = 0; i < 3; i++){
            board.add(new ArrayList<BoardSquare>());
        }
        for (int i = 0; i < board.size(); i++){
            for (int j = 0; j < 4; j++){
                board.get(i).add(new BoardSquare(deck.getTopCard(),i,j));
            }
        }
    }
    public void replaceCard(Card ca, int r, int co){
        board.get(r).set(co,new BoardSquare(ca,r,co));
    }
    public BoardSquare getBoardSquare(int r, int c){
        return board.get(r).get(c);
    }
    public void add3(Deck d){
        for (int i = 0; i < board.size(); i++){
            board.get(i).add(new BoardSquare(d.getTopCard(),i,board.get(i).size()));
        }
    }

    public Card getCard(int r, int c){
        return board.get(r).get(c).getCard();
    }

    public int numRows(){
        return board.size();
    }
    
    public int numInRows(){
        return board.getFirst().size();
    }

    @Override
    public String toString(){
        String s = "";
        for (int i = 0; i < board.size(); i++){
            for (int j = 0; j < board.get(i).size(); j++){
                s += board.get(i).get(j).getCard().toString() + " ";
            }
            s += "\n";
        }
        return s;
    }
}