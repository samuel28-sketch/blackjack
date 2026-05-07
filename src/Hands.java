import java.util.ArrayList;

public class Hands {
    boolean player;
    int handValue;
    ArrayList<Card> hand;
    int money;
    int bet;

    public Hands (boolean player){
        this.player = player;
        hand = new ArrayList<>();

    }

    public void clearHand(){
            hand.clear();
            handValue =0;
    }



}
