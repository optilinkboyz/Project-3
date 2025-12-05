import java.util.ArrayList;


public class SafeComputer extends Computer
{
    private ArrayList<Test> theTests;
    
    public SafeComputer(OperatingSystem dasOs, ArrayList<Test> theTests){
        super(dasOs);
        this.theTests = theTests;
    }
    
    @Override
    public boolean boot(){
        for(Test currentTest : theTests){
            boolean testResult = test(currentTest);
            
            if(!testResult){
                return false;
            }
        }
        return super.boot();
    }
}