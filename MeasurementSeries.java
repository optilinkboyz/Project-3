import java.util.ArrayList;


public class MeasurementSeries
{
    public static ArrayList<Double> getMeasurementSeries(Measurement m){
        ArrayList<Double> series = new ArrayList<>();
        
        if(m == null){
            return series;
        }
        
        Measurement start = m;
        
        while(start.getPrevious() != null){
            start = start.getPrevious();
        }
        
        Measurement current = start;
        while(current != null){
            series.add(current.getValue());
            current = current.getNext();
        }
        return series;
        
    }
}