

public class LabeledMeasurement extends Measurement
{
    private String label;
    
    LabeledMeasurement(Measurement previous, double value, String label){
        super(previous, value);
        this.label = label;
        
    }
    
    public String getLabel(){
        return label;
    }
    
    
    /**
     * Measurement can be mix with label in Measurement series because LabeledMeasurement inherit from Measurement
     */
}