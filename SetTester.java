public class SetTester
{
   public static void main(String [] args)
   {
      //testCard(); 
      /* desired output:
      
         SOLID
         false      
      */
      //testDeck();
      /*
      2_GREEN_SQUIGGLE_OUTLINE    2_PURPLE_OVAL_SOLID    1_PURPLE_OVAL_SOLID    2_RED_DIAMOND_OUTLINE    
      2_RED_SQUIGGLE_SOLID    1_PURPLE_DIAMOND_SOLID    1_PURPLE_SQUIGGLE_OUTLINE    3_PURPLE_OVAL_SOLID    
      3_RED_DIAMOND_OUTLINE    3_GREEN_OVAL_HATCHED    2_GREEN_OVAL_OUTLINE    1_GREEN_OVAL_SOLID    
    
      2_GREEN_SQUIGGLE_OUTLINE
      2_GREEN_SQUIGGLE_OUTLINE    2_PURPLE_OVAL_SOLID    1_PURPLE_OVAL_SOLID    2_RED_DIAMOND_OUTLINE    
      2_RED_SQUIGGLE_SOLID    1_PURPLE_DIAMOND_SOLID    1_PURPLE_SQUIGGLE_OUTLINE    3_PURPLE_OVAL_SOLID    
      3_RED_DIAMOND_OUTLINE    3_GREEN_OVAL_HATCHED    2_GREEN_OVAL_OUTLINE    1_GREEN_OVAL_SOLID    
      
      not a set
      1_RED_OVAL_OUTLINE    1_RED_OVAL_SOLID    1_RED_OVAL_HATCHED    1_RED_DIAMOND_OUTLINE    
      1_RED_DIAMOND_SOLID    1_RED_DIAMOND_HATCHED    1_RED_SQUIGGLE_OUTLINE    1_RED_SQUIGGLE_SOLID    
      1_RED_SQUIGGLE_HATCHED    1_GREEN_OVAL_OUTLINE    1_GREEN_OVAL_SOLID    1_GREEN_OVAL_HATCHED    
      
      1_RED_OVAL_OUTLINE
      1_RED_OVAL_OUTLINE    1_RED_OVAL_SOLID    1_RED_OVAL_HATCHED    1_RED_DIAMOND_OUTLINE    
      1_RED_DIAMOND_SOLID    1_RED_DIAMOND_HATCHED    1_RED_SQUIGGLE_OUTLINE    1_RED_SQUIGGLE_SOLID    
      1_RED_SQUIGGLE_HATCHED    1_GREEN_OVAL_OUTLINE    1_GREEN_OVAL_SOLID    1_GREEN_OVAL_HATCHED    
      
      set     
       */
      
      //testBoardSquare();
      /* desired output
      2_GREEN_OVAL_OUTLINE at 0, 0 false
      2_RED_OVAL_HATCHED at 4, 3 true
      */
   
      testBoard();
      /* desired output (remember, it's random, so you're will have different cards
      3_PURPLE_DIAMOND_SOLID    1_RED_SQUIGGLE_SOLID    1_RED_OVAL_OUTLINE    3_GREEN_SQUIGGLE_SOLID    
      1_RED_DIAMOND_SOLID    2_GREEN_DIAMOND_SOLID    3_PURPLE_SQUIGGLE_HATCHED    2_GREEN_OVAL_OUTLINE    
      3_GREEN_OVAL_HATCHED    1_PURPLE_DIAMOND_HATCHED    2_PURPLE_DIAMOND_OUTLINE    1_PURPLE_SQUIGGLE_SOLID    
   
      3_PURPLE_DIAMOND_SOLID
      3_PURPLE_DIAMOND_SOLID    1_RED_SQUIGGLE_SOLID    1_RED_OVAL_OUTLINE    3_GREEN_SQUIGGLE_SOLID    
      1_RED_DIAMOND_SOLID    2_GREEN_DIAMOND_SOLID    3_PURPLE_SQUIGGLE_HATCHED    2_GREEN_OVAL_OUTLINE    
      3_GREEN_OVAL_HATCHED    1_PURPLE_DIAMOND_HATCHED    2_PURPLE_DIAMOND_OUTLINE    1_PURPLE_SQUIGGLE_SOLID    
      */
   }
   public static void testCard()
   {
      Card c1 = new Card(Card.Number.ONE,Card.Color.RED,Card.Shape.OVAL,Card.Fill.SOLID);
      Card c2 = new Card(Card.Number.TWO,Card.Color.RED,Card.Shape.OVAL,Card.Fill.OUTLINE);
      Card c3 = new Card(Card.Number.TWO,Card.Color.RED,Card.Shape.OVAL,Card.Fill.OUTLINE);
      System.out.println(c1.getFill().name());
      System.out.println(Card.isSet(c1,c2,c3));
   }   
   public static void testDeck()
   {
      Deck d = new Deck();
      d.shuffle();
      Board b = new Board(d);
      System.out.println(b);
      System.out.println(b.getCard(0,0));
      System.out.println(b);

      if (Card.isSet(b.getCard(0,0), b.getCard(0,1), b.getCard(0,2)))
         System.out.println("set");
      else
         System.out.println("not a set");   
   
      // an unshuffled deck will provide a set
      d = new Deck();
      
      b = new Board(d);
      System.out.println(b);
      System.out.println(b.getCard(0,0));
      System.out.println(b);

      if (Card.isSet(b.getCard(0,0), b.getCard(1,0), b.getCard(2,0)))
         System.out.println("set");
      else
         System.out.println("not a set");   
   
   }
   public static void testBoardSquare()
   {
      BoardSquare b;
      b = new BoardSquare(new Card(Card.Number.TWO,Card.Color.GREEN,Card.Shape.OVAL,Card.Fill.OUTLINE), 0, 0);
   
      System.out.printf("%s at %d, %d %b\n",b.getCard(),b.getRow(), b.getColumn(), b.getSelected());
      b.setSelected(true);
      b.setCard(new Card(Card.Number.TWO,Card.Color.RED,Card.Shape.OVAL,Card.Fill.HATCHED));
      b.setRow(4);
      b.setCol(3);
      System.out.printf("%s at %d, %d %b\n",b.getCard(),b.getRow(), b.getColumn(), b.getSelected());
   }
   public static void testBoard()
   {
      Deck d = new Deck();
      d.shuffle();
      Board b = new Board(d);
      System.out.println(b);
      System.out.println(b.getCard(0,0));
      System.out.println(b);
  
   
   }



}