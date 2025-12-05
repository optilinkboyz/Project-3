

public class Measurement
{
    private Measurement previous;
    private Measurement next;
    private double value;
    
    public Measurement(Measurement previous, double value){
        this.previous = previous;
        this.next = null;
        this.value = value;
        
        //Link both previous and next...
        if(previous != null){
            previous.next = this;
        }
    }
    
    public Measurement getPrevious(){
        return previous;
    }
    
    public Measurement getNext(){
        return next;
    }
    
    public double getValue(){
        return value;
    }
}