import java.util.ArrayList;


public class SortBulbs
{
    public static void sort(ArrayList<LightBulb> theBulbs){
        if(theBulbs == null || theBulbs.isEmpty()){
            return ;
        }
        
        ArrayList<LightBulb> working = new ArrayList<>();
        ArrayList<LightBulb> broken = new ArrayList<>();
        
        for(LightBulb bulb : theBulbs){
            if(bulb.works()){
                working.add(bulb);
            } else{
                broken.add(bulb);
            }
        }
        
        theBulbs.clear();
        theBulbs.addAll(working);
        theBulbs.addAll(broken);
        
    }
}