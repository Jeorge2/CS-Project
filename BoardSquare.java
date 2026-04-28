public class BoardSquare{
    private Card card;
    private int row;
    private int col;
    private boolean selected;
    public BoardSquare(Card ca, int r, int co){
        card = ca;
        row = r;
        col = co;
    }

    public Card getCard(){
        return card;
    }
    public void setCard(Card c){
        card = c;
    }
    public int getRow(){
        return row;
    }
    public void setRow(int r){
        row = r;
    }
    public int getColumn(){
        return col;
    }
    public void setCol(int c){
        col = c;
    }
    public boolean getSelected(){
        return selected;
    }
    public void setSelected(boolean b){
        selected = b;
    }

    @Override
    public String toString(){
        return String.format("%s %d %d",card.toString(),row,col);
    }
}