import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

/**
 * The MainPanel class represents the main game interface panel
 * for the Game of Set. It manages the layout of the visible card grid,
 * control buttons (Exit and Add3), and the game state display such as
 * the number of cards remaining in the deck.
 *
 * This panel is contained within the main GameGUI frame and
 * communicates directly with the Game object to update the board
 * whenever player actions occur.
 *
 * Responsibilities include:
 *   -Creating and organizing the CardPanel grid
 *   -Handling button actions (exit and add-three-cards)
 *   -Displaying the count of remaining cards
 *   -Refreshing the display when the board changes
 */
public class MainPanel extends JPanel implements ActionListener 
{

    /** Button used to exit the game. */
    private JButton exitButton;

    /** Button used to add three new cards to the board. */
    private JButton addThreeButton;

    /** Card width in pixels. */
    private int cardWidth;

    /** Card height in pixels. */
    private int cardHeight;

    /** Space (padding) between cards. */
    private int cardSpacing;

    /** Maximum number of cards that can be displayed on the board. */
    private static final int MAX_CARDS_DISPLAYED = 18;

    /**
     * Constructs the main panel for the Game of Set.
     * Initializes the Game object, sets up layout and buttons,
     * and draws the initial grid of cards.
     */
    public MainPanel()
    {

        // Set initial display parameters
        cardWidth = 80;
        cardHeight = 120;
        cardSpacing = 10;

        // Create the Exit button
        exitButton = new JButton("EXIT");
        exitButton.setPreferredSize(new Dimension(80, 40));
        exitButton.setBounds(230, 600, 100, 40);
        exitButton.setFont(new Font("Serif", Font.BOLD, 20));
        exitButton.addActionListener(this);

        // Create the Add 3 button
        addThreeButton = new JButton("ADD 3");
        addThreeButton.setPreferredSize(new Dimension(80, 40));
        addThreeButton.setBounds(420, 600, 150, 80);
        addThreeButton.setFont(new Font("Serif", Font.BOLD, 20));
        addThreeButton.addActionListener(this);

        // Set size of panel and draw initial grid
        setPreferredSize(new Dimension(750, 550));
        drawGrid();
    }

    /**
     * Paints overlay information such as the number of remaining cards.
     * This method is called automatically by Swing whenever the panel
     * needs to be refreshed.
     *
     * @param g the Graphics context used for drawing
     */
    @Override
    public void paintComponent(Graphics g)
     {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Serif", Font.BOLD, 40));
        g2.drawString("Graphics lab!", 150, 450);        


    }

    /**
     * Draws or redraws the grid of {@link CardPanel} objects based on
     * the current game state.
     *
     * Each CardPanel represents one card in the game's board,
     * arranged in a GridLayout. The grid is refreshed whenever
     * the player adds cards or finds a set.
     */
    public void drawGrid()
     {
         JPanel cards = new JPanel(new GridLayout(2,2, 0, 0));
         cards.setBounds(0, 0, 2 * cardWidth, 3 * cardHeight);
         try
         {
            CardPanel panel;
            panel = new CardPanel(0, 0,
                                    ImageIO.read(new File("cards/1_GREEN_DIAMOND_HATCHED.png")),
                                    cardSpacing,this);
            panel.setPreferredSize(new Dimension(cardWidth, cardHeight));
            panel.setOpaque(true);
            panel.setBackground(Color.BLACK);
            cards.add(panel);

            
          } catch (IOException e) {
                    System.err.printf("File read faillure");

          }


        // Remove existing components and re-add updated grid and buttons
        removeAll();
        add(cards);
        add(addThreeButton);
        add(exitButton);

        revalidate();
        repaint();
    }

    /**
     * Handles button click events for both the "EXIT" and "ADD 3" buttons.
     *
     * @param e the ActionEvent triggered by button clicks
     */
    @Override
    public void actionPerformed(ActionEvent e) 
    {
        if (e.getSource() == exitButton)
         {

        }

        if (e.getSource() == addThreeButton) 
        {


        }
    }
}