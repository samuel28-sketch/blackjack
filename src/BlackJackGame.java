//vvvvvvvvvvvvvvvvvvvvvvvvvvvvvv DON'T CHANGE! vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv
// Graphics Libraries
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferStrategy;
import java.util.ArrayList;
import java.util.Random;

//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
public class BlackJackGame implements Runnable, KeyListener {

    //Sets the width and height of the program window
    final int WIDTH = 1000;
    final int HEIGHT = 700;

    Hands player;
    Hands dealer;
    ArrayList<Card> deck = new ArrayList<>();
    ArrayList<Card> discard = new ArrayList<>();
    Random random = new Random();
    boolean firstHandPlayed;
    boolean secondHandPlayed;


    //Variable Definition Section
    //You can set their initial values too
    // Like Mario mario = new Mario(); //





    // Initialize your variables and construct your program objects here.
    public BlackJackGame() { // BasicGameApp constructor
        setUpGraphics();

        //variable and objects
        //create (construct) the objects needed for the game


    player = new Hands(true);
    dealer = new Hands(false);
    for (int y = 1; y<14; y++) {
        for (int x = 1; x < 5; x++) {
            Card newCard = new Card(y, x);
            deck.add(newCard);
            }
        }


    }
    // end BasicGameApp constructor

    public void moveThings() {
        //call the move() code for each object  -

    }

    //Paints things on the screen using bufferStrategy
    private void render() {
        Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
        g.clearRect(0, 0, WIDTH, HEIGHT);

        //draw the images
        // Signature: drawImage(Image img, int x, int y, int width, int height, ImageObserver observer)



        // Keep the code below at the end of render()
        g.dispose();
        bufferStrategy.show();
    }














    //XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
//vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv DON'T CHANGE! vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv
    //Declare the variables needed for the graphics
    public JFrame frame;
    public Canvas canvas;
    public JPanel panel;
    public BufferStrategy bufferStrategy;

    // PSVM: This is the code that runs first and automatically
    public static void main(String[] args) {
        BlackJackGame ex = new BlackJackGame();   //creates a new instance of the game
        new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method
    }

    // main thread
    // this is the code that plays the game after you set things up
    public void run() {
        //for the moment we will loop things forever.
        while (true) {
            moveThings();  //move all the game objects
            render();  // paint the graphics
            pause(10); // sleep for 10 ms
        }
    }

    //Pauses or sleeps the computer for the amount specified in milliseconds
    public void pause(int time ) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
        }
    }

    private Image getImage(String filename){
        return Toolkit.getDefaultToolkit().getImage(filename);
    }

    //Graphics setup method
    private void setUpGraphics() {
        frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.

        panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
        panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
        panel.setLayout(null);   //set the layout

        // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
        // and trap input events (Mouse and Keyboard events)
        canvas = new Canvas();
        canvas.setBounds(0, 0, WIDTH, HEIGHT);
        canvas.setIgnoreRepaint(true);

        canvas.addKeyListener(this);

        panel.add(canvas);  // adds the canvas to the panel.

        // frame operations
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
        frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
        frame.setResizable(false);   //makes it so the frame cannot be resized
        frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!

        // sets up things so the screen displays images nicely.
        canvas.createBufferStrategy(2);
        bufferStrategy = canvas.getBufferStrategy();
        canvas.requestFocus();
        System.out.println("DONE graphic setup");
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keycode=e.getKeyCode();

        if (keycode == KeyEvent.VK_E){
            if (firstHandPlayed){
                draw(player);
                printHand(dealer);
                printHand(player);
                if (player.handValue>21){endRound();}
                if (player.handValue==21){dealerAI();}
            }
            else {
                player.bet=100; //TEST CODE
                draw(dealer);
                printHand(dealer);
                draw(player);
                draw(player);
                printHand(player);
                firstHandPlayed = true;
            }
        }

        if (keycode == KeyEvent.VK_R && firstHandPlayed){
            dealerAI();
        }



    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

    public void draw (Hands hand){
        int deckSize = deck.size();
        if (deckSize==0){
            deck.addAll(discard);
            discard.clear();
        }
        else {
            Card card = deck.get(random.nextInt(deckSize));
            hand.hand.add(card);
            deck.remove(card);
            discard.add(card);
        }
    }

    public void updateHand(Hands hand) {
        hand.handValue = 0;
        for (Card card : hand.hand) {
            if (card.value > 1 && card.value <= 10) {
                hand.handValue += card.value;
            } else if (card.value >= 11 && card.value <= 13) {
                hand.handValue += 10;
            } else if (card.value == 1) {
                if (hand.handValue < 12) {
                    hand.handValue += 11;
                } else {
                    hand.handValue += 1;
                }
            }
        }
    }


    public void printHand (Hands hand){
        int handSize = hand.hand.size();
        String value = "";
        String suit = "";
        hand.handValue=0;
        System.out.println();
        if (hand.player) {System.out.println("player's hand:");}
        else {System.out.println("dealer's hand:");}
        for (Card card:hand.hand){
            if (card.value>1&&card.value<=10){
                value += card.value + " of";
                hand.handValue+=card.value;
            }
            else if (card.value==11){
                value+= "queen of";
                hand.handValue+=10;
            }
            else if (card.value==12){
                value+= "king of";
                hand.handValue+=10;
            }
            else if (card.value==13){
                value+= "jack of";
                hand.handValue+=10;
            }
            else if (card.value==1){
                value+= "ace of";
                if (hand.handValue<12) {
                    hand.handValue += 11;
                }
                else if (hand.handValue>10) {hand.handValue+=1;}
            }
            if (card.suit==1){
                value+=" diamonds";
            }
            else if (card.suit==2){
                value+=" spades";
            }
            else if (card.suit==3){
                value+=" hearts";
            }
            else if (card.suit==4){
                value+=" clubs";
            }
System.out.println(value);
            value = "";
        }
        System.out.println(hand.handValue);
    }

    public void dealerAI (){
        if (!secondHandPlayed){
            draw(dealer);
            secondHandPlayed=true;
            printHand(dealer);
        }
        if (dealer.handValue < player.handValue && dealer.handValue <=21){
            draw(dealer);
            printHand(dealer);
            dealerAI();
        }
        else {
            endRound();
        }
    }

    public void endRound() {
        if (player.handValue > 21) {
            player.money -= player.bet;
        } else if (dealer.handValue > 21) {
            player.money += player.bet;
        } else if (player.handValue==21&& !(player.handValue ==dealer.handValue)){
            player.money += (int)(player.bet*1.5);
        } else if (player.handValue < dealer.handValue) {
            player.money -= player.bet;
        } else if (player.handValue > dealer.handValue) {
            player.money += player.bet;
        }

        player.bet=0;
        player.clearHand();
        dealer.clearHand();
        System.out.println(player.money);
        firstHandPlayed=false;
        secondHandPlayed=false;
    }
    //integer.ParsInt

//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
//XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
}