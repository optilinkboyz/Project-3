

public class BarrierSystem
{
    private String type;
    
    //Constructor
    public BarrierSystem(String type){
        this.type = type;
    }
    
    //Method for open for entry into the garage
    public ParkingCard openForEntry(){
        ParkingCard card = new ParkingCard();
        return card;
    }
    
    public boolean openForExit(ParkingCard aCard){
        if(aCard != null && aCard.hasPaymentBooked()){
            return true;
        } else{
            return false;
        }
    }
    
    public String getType(){
        return type;
    }
}