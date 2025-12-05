

public class LightBulb
{
    private boolean w;
    
    public LightBulb(boolean w){
        this.w = w;
    }
    
    public boolean works(){
        return this.w;
    }
    
    public String toString(){
        return ""+w;
    }
}