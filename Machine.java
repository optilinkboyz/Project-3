

public class Machine
{
    private String type;
    private boolean on;
    private boolean open;
    
    
    public Machine(String type){
        this.type = type;
        this.on = false;
        this.open = false;
    }
    
    public void switchOn(){
        on = true;
    }
    
    public void switchOff(){
        on = false;
    }
    
    public void open(){
        open = true;
    }
    
    public void close(){
        open = false;
    }
    
    public boolean isOn(){
        return on;
    }
    
    public boolean istOpen(){
        return open;
    }
    
    
}