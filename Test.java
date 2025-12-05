

public class Test
{
    private String testName;
    private boolean shouldPass;
    
    public Test(String testName, boolean shouldPass){
        this.testName = testName;
        this.shouldPass = shouldPass;
    }
    
    public String getTestName(){
        return testName;
    }
    
    public boolean shouldPass(){
        return shouldPass;
    }
}