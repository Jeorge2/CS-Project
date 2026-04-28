import java.util.ArrayList;

public class Game {
    private Deck deck;
    private Board board;
    private ArrayList<BoardSquare> selected;
    public Game(){
        deck = new Deck();
        board = new Board(deck);
        selected = new ArrayList<BoardSquare>();
    }
    //return if the deck and board contain no more cards
    public boolean outOfCards(){
        return board.numInRows() == 0 && deck.isEmpty();
    }
    //add the card in the row and column listed to the selected cards
    public void addToSelected(int row, int col){
        selected.add(board.getBoardSquare(row, col));
        board.getBoardSquare(row, col).setSelected(true);
    }
    //return the size of the selected cards arraylist
    public int numSelected(){
        return selected.size();
    }
    //Check to see if the selected cards form a set, if not, unselect all of them

    //current problems with this replacing cards
    public boolean testSelected(){
        if (Card.isSet(selected.get(0).getCard(), selected.get(1).getCard(), selected.get(2).getCard())){
            for (int i = 0; i < selected.size(); i++){
                BoardSquare b = selected.get(i);
                b.setSelected(false);
                selected.remove(i);
                board.replaceCard(b.getCard(), b.getRow(), b.getColumn());
            }
            return true;
        }else{
            for (int i = selected.size() - 1; i >= 0; i--){
                BoardSquare b = selected.get(i);
                b.setSelected(false);
                selected.remove(i);
            }
            return false;
        }
    }
    //remove the selected card in the row and column listed from the selected cards
    public void removeSelected(int row, int col){
        selected.remove(board.getBoardSquare(row, col));
        board.getBoardSquare(row, col).setSelected(false);
    }
    //add three cards to the board
    public void add3(){
        board.add3(deck);
    }
    //return the arraylist of selected cards
    public ArrayList<BoardSquare> getSelected(){
        return selected;
    }

    @Override
    public String toString(){
        return board.toString();
    }
}