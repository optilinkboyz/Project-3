

public class Computer
{
    private OperatingSystem dasOs;
    
    public Computer(OperatingSystem dasOs){
        this.dasOs = dasOs;
    }
    
    public boolean test(Test theTest){
        boolean result = theTest.shouldPass();
        
        if(result){
            return result;
        } else {
            return false;
        }
    }
    
    public boolean boot(){
        return true;
    }
    
    protected OperatingSystem getOs(){
        return dasOs;
    }
}