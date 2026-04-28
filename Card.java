public class Card
{
    public enum Color
    {
        RED, GREEN, PURPLE;
    }
    private Color color;
    public enum Number
    {
        ONE,TWO,THREE;
    }
    private Number number;
    public enum Shape
    {
        SQUIGGLE,OVAL,DIAMOND;
    }
    private Shape shape;
    public enum Fill
    {
        OUTLINE,SOLID,HATCHED;
    }
    private Fill fill;
    public static boolean isSet(Card c1, Card c2, Card c3){
        boolean allSameNumber = (c1.getNumber() == c2.getNumber() && c2.getNumber() == c3.getNumber());
        boolean allDifferentNumber = (c1.getNumber() != c2.getNumber() && c2.getNumber() != c3.getNumber() && c1.getNumber() != c3.getNumber());
        boolean allSameColor = (c1.getColor() == c2.getColor() && c2.getColor() == c3.getColor());
        boolean allDifferentColor = (c1.getColor() != c2.getColor() && c2.getColor() != c3.getColor() && c1.getColor() != c3.getColor());
        boolean allSameShape = (c1.getShape() == c2.getShape() && c2.getShape() == c3.getShape());
        boolean allDifferentShape = (c1.getShape() != c2.getShape() && c2.getShape() != c3.getShape() && c1.getShape() != c3.getShape());
        boolean allSameFill = (c1.getFill() == c2.getFill() && c2.getFill() == c3.getFill());
        boolean allDifferentFill = (c1.getFill() != c2.getFill() && c2.getFill() != c3.getFill() && c1.getFill() != c3.getFill());
        return (allSameNumber || allDifferentNumber) && (allSameColor || allDifferentColor) && (allSameShape || allDifferentShape) && (allSameFill || allDifferentFill);
    }
    public Card(Number n, Color c, Shape s, Fill f)
    {
        number = n;
        color = c;
        shape = s;
        fill = f;
    }
    public Color getColor()
    {
        return color;
    }
    public Number getNumber()
    {
        return number;
    }
    public Shape getShape()
    {
        return shape;
    }
    public Fill getFill()
    {
        return fill;
    }
    @Override
    public String toString()
    {
        int num = 0;
        if (number.name().equals("ONE")){
            num = 1;
        }else if(number.name().equals("TWO")){
            num = 2;
        }else if (number.name().equals("THREE")){
            num = 3;
        }
        return String.format("%d_%s_%s_%s",num,color.name(),shape.name(),fill.name());
    }
}


