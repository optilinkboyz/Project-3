

public class CoffeeMachineFinite extends Kaffeeautomat
{
    private int maxNumber;
    private int availableCoffees;
    
    /**
     * Constructor for the coffeeMachineFinite
     */
    public CoffeeMachineFinite(int price, int maxNo){
        super(price);
        this.maxNumber = maxNo;
        this.availableCoffees = maxNo;
    }
    /**
     * Return large coffee if coffees are sstill available
     */
    @Override
    public Kaffee gibGrossen(){
        if(availableCoffees <= 0){
            return null;
        }
        Kaffee k = super.gibGrossen();
        
        if(k != null){
            availableCoffees--;
        }
        return k;
    }
    
    /**
     * Return a small coffee if coffees are still available
     */
    @Override
    public Kaffee gibKleinen(){
        if(availableCoffees <= 0){
            return null;
        }
        Kaffee k = super.gibKleinen();
        
        if(k != null){
            availableCoffees--;
        }
        return k;
    }
    /**
     * Refills the machine to the maximum number of coffees
     */
    public void fill(){
        availableCoffees = maxNumber;
        
    }
    
    /**
     * Returns the number of available coffees
     */
    public int getAvailableCoffees(){
        return availableCoffees;
    }
    /**
     * Returns the maximum number of coffees
     */
    public int getMaxNumber(){
        return maxNumber;
    }
    
    
}