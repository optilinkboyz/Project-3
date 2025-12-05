

public class ParkingCard
{
    private static int cardCount = 0;
    private int cardId;
    private boolean paymentBooked;
    
    //Constructor for ParkingCard without parameter
    public ParkingCard(){
        this.cardId = ++cardCount; //increment before use
        this.paymentBooked = false;
    }
    //Confirm payment method
    public void bookPayment(){
        this.paymentBooked = true;
    }
    //
    public boolean hasPaymentBooked(){
        return paymentBooked;
    }
    
    //Return card Id
    public int getCardId(){
        return cardId;
    }
}