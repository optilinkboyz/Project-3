

public class SafeMachine extends Machine
{
    public SafeMachine(String type){
        super(type);
    }
    
    @Override
    
    public void switchOn(){
        if(istOpen()){
            System.out.println("Can not switch on an open machine");
        } else{
            super.switchOn();
        }
    }
    
    @Override
    public void open(){
        if(isOn()){
            System.out.println("Can not open a machine that is on.");
        }else{
            super.open();
        }
    }
}