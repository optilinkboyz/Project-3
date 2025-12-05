import java.util.ArrayList;

/**
 * Ein Kaffeeautomat zum Testen
 */
public class Kaffeeautomat
{
    private int preis;
    private int einwurf;
    private int gesamt;
    private int zucker; 
    private boolean milch; 
    private Kasse kasse;
    
    private static final int DEFAULT_ZUCKER = 2;
    
    public Kaffeeautomat(int preis)
    {
        this.preis = preis;
        this.gesamt = 0;
        this.kasse = new Kasse();
        this.zucker = DEFAULT_ZUCKER;
        this.milch = true;
        this.einwurf = 0;
    }
    
    /**
     * Schaltet Milchwunsch um
     */
    public boolean milch()
    {
        this.milch = !this.milch;
        return this.milch;
    }
    
    /**
     * Erhöht Zuckermenge
     */
    public void mehrZucker()
    {
        this.zucker++;
    }
    
    /**
     * Verringert Zuckermenge (mindestens 0)
     */
    public void wenigerZucker()
    {
        if(this.zucker > 0) {
            this.zucker--;
        }
    }
   
    /**
     * Wirft Münze ein
     * FIXED: Aktualisiert jetzt einwurf korrekt
     */
    public void einwerfen(Muenze m)
    {
        if(m != null && m.getWert() > 0) {
            kasse.einzahlen(m);
            einwurf += m.getWert();  // ← FIX: Update einwurf!
        } else {
            System.out.println("Ungültige Münze");
        }
    }
    
    /**
     * Gibt Verlängerten zurück
     */
    public Kaffee gibGrossen()
    {
        Kaffee k = null;
        
        if(einwurf >= preis) {
            k = new Kaffee(true);
            k.gibZuckerHinzu(this.zucker);
            if(this.milch) {
                k.gibMilchHinzu(); 
            }
            
            gesamt += preis;
            einwurf -= preis;  
            resetEinstellungen();
        }
        return k;
    }
    
    /**
     * Gibt Espresso zurück
     */
    public Kaffee gibKleinen()
    {
        Kaffee k = null;
        
        if(einwurf >= preis) {
            k = new Kaffee(false);
            k.gibZuckerHinzu(this.zucker);
            if(this.milch) {
                k.gibMilchHinzu(); 
            }
            
            gesamt += preis;
            einwurf -= preis;
            resetEinstellungen();
        }
        return k;
    }
    
    /**
     * Gibt Wechselgeld zurück
     * FIXED: Gibt nur eingeworfenes Geld zurück, nicht gesamte Kasse
     */
    public ArrayList<Muenze> getWechselgeld()
    {
        ArrayList<Muenze> wechselgeld = kasse.auszahlen(einwurf);
        einwurf = 0;
        return wechselgeld;
    }
    
    /**
     * Setzt Zucker und Milch auf Standardwerte zurück
     */
    private void resetEinstellungen()
    {
        this.zucker = DEFAULT_ZUCKER;
        this.milch = true;
    }
    
    /**
     * Gibt aktuellen Einwurf zurück
     */
    public int getEinwurf()
    {
        return einwurf;
    }
    
    /**
     * Gibt Gesamteinnahmen zurück
     */
    public int getGesamt()
    {
        return gesamt;
    }
    
    /**
     * Gibt aktuellen Preis zurück
     */
    public int getPreis()
    {
        return preis;
    }
}