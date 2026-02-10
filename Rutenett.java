public class Rutenett {
    int antRader; //instansvariabler
    int antKolonner;
    Celle[][] rutene;
    
    public Rutenett(int antRader, int antKolonner) { //tar inn parameter ant
        this.antRader = antRader;
        this.antKolonner = antKolonner;
        rutene = new Celle[antRader][antKolonner];
    }
    /**
     * tar inn rad og kol for å oprette ny celle med rad og kol
     * 
     * og setter settlevende med 1/3 sannsynlighet for å være sant
     */
    public void lagCelle(int rad, int kol) { 
        Celle celle = new Celle();
        if (Math.random() <= 0.3333) {
            celle.settLevende();
        }
        rutene[rad][kol] = celle;
        
    }
    /**Bruker lagvelle og går gjennom rutenettet og bruker lagcelle for å 
     * fylle med celler
     */
    public void fyllMedTilfeldigeCeller() {
        for (int i = 0; i < antRader; i++) {
            for (int j = 0; j < antKolonner; j++) {
                lagCelle(i, j);
            }
        }
    }
    
    
    public Celle hentCelle(int rad, int kol) {
        if (rad < 0 || rad >= antRader || kol < 0 || kol >= antKolonner) {
            return null;
        }
        return rutene[rad][kol];
    }
    
    public void tegnRutenett() {
        
        for (int i = 0; i < antRader; i++) {
            for (int j = 0; j < antKolonner; j++) {
                System.out.print(rutene[i][j].hentStatusTegn() + " ");
            }
            System.out.println();
        }
    }
    
    /**
     * går gjennom maks/min rad of kol og hvis
     * rad=kol så fortsetter det, hvis nabo ikke r null så fortsetter de
     * å leggerrilnabo md nabo definert som hentCelle(i,j) i rutene[i][j]
     */
    public void settNaboer(int rad, int kol) {
        Celle celle = rutene[rad][kol];
        
        
        for (int i = rad - 1; i <= rad + 1; i++) {
            for (int j = kol - 1; j <= kol + 1; j++) {
                
                if (i == rad && j == kol) {
                    continue;
                }
                
                Celle nabo = hentCelle(i, j);
                if (nabo != null) { 
                    celle.leggTilNabo(nabo);
                }
            }
        }
    }
    
    /**
     * Bruker settNaboer for å koble dem sammen etter å ha gått  gjennom de
     * og kobler dem
     */
    public void kobleAlleCeller() {
        for (int i = 0; i < antRader; i++) {
            for (int j = 0; j < antKolonner; j++) {
                settNaboer(i, j);
            }
        }
    }
    
    /**Bruker antall, går gjennom og returnerer antall levende 
     * ved å bruke erLevende i rutene for i og j og returnerer
     */
    public int antallLevende() {
        int antall = 0;
        for (int i = 0; i < antRader; i++) {
            for (int j = 0; j < antKolonner; j++) {
                if (rutene[i][j].erLevende()) {
                    antall++;
                }
            }
        }
        return antall;
    }
}
