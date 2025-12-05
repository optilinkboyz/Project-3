

public class BarrierSystemWithCapa extends BarrierSystem
{
    private int capa;
    private int currentOccupancy;
    
    public BarrierSystemWithCapa(String type, int capa){
        super(type);
        this.capa = capa;
        this.currentOccupancy = 0;
    }
    
    @Override
    public ParkingCard openForEntry(){
        if(currentOccupancy >= capa){
            return null;
        }
        
        ParkingCard card = super.openForEntry();
        currentOccupancy++;
        return card;
    }
    
    @Override
    public boolean openForExit(ParkingCard aCard){
        boolean exitSuccessful = super.openForExit(aCard);
        
        if(exitSuccessful){
            currentOccupancy--;
        }
        return exitSuccessful;
    }
    
    public int getNoFreeSpace(){
        int freeSpace = 0;
        freeSpace = capa - currentOccupancy;
        
        return freeSpace;
    }
}