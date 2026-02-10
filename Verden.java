public class Verden {
    Rutenett rutenett;
    int genNr;
   /**
    * tar omm ant kolonner og antRader med genNr=0
    * definierer rutenettet med med og
    * bruker metode fyllmedtrilfeldigeceller og koblealleceller
    **/
    public Verden(int antRader, int antKolonner) { 
        rutenett = new Rutenett(antRader, antKolonner);
        genNr = 0;
        rutenett.fyllMedTilfeldigeCeller();
        rutenett.kobleAlleCeller();
    }
    
    public void tegn() { //Outputer gennr og antall levende i rutenettet og bruker tegnrutenett fra 
        rutenett.tegnRutenett();
        System.out.println("GenNr" + genNr);
        System.out.println("Det er " + rutenett.antallLevende() + " levende celler.");
    }
    
    public void oppdatering() { 
        
        //gåt gjennom rutenett for i og j for å telle levende naboer og oppdatere status 
        for (int i = 0; i < rutenett.antRader; i++) {
            for (int j = 0; j < rutenett.antKolonner; j++) {
                rutenett.rutene[i][j].tellLevendeNaboer();
            }
        }
        
        for (int i = 0; i < rutenett.antRader; i++) { //går gjennom alle celler 
            for (int j = 0; j < rutenett.antKolonner; j++) {
                rutenett.rutene[i][j].oppdaterStatus();
            }
        }
        
        genNr++; //Oppdaterer antall genNR
    }
}
