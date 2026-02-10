 
 public class Celle {
    public boolean levende;  // Definerer valiabler her
    public Celle[] naboer;
    public int antNaboer;
    public int antLevendeNaboer;
    public Celle() { // Konstruktør
        levende = false; //Starter død
        naboer = new Celle[8]; // 8 naboer i array
        antNaboer = 0;
        antLevendeNaboer = 0;
    }
    public void settDød() {  // levende er false så dn er død
        levende = false; }
    public void settLevende() {
        levende = true; }
    public boolean erLevende() {  // returnerer levende som erlevende
        return levende; }
    public char hentStatusTegn() { //Returnerer O for levende og . for død
        if (erLevende()) {
            return 'O';} 
            else {
            return '.';}
    }
    //hvis naboer er under 8 blir 
    public void leggTilNabo(Celle nabo) { 
        if (antNaboer < 8) { //maks et 8 naboer
            naboer[antNaboer] = nabo; //legges i naboer
            antNaboer++; //øker antNaboer
            
        }
    }
    public void tellLevendeNaboer() {
        antLevendeNaboer = 0;//starter med 0 naboer
        for (int i = 0; i < antNaboer; i++) { //går gjennom naboer med maks betingelse på antNaboer og +1
            if (naboer[i].erLevende()) { //hvis naboer[i] er levende øker antlevendenaboer med 1
                antLevendeNaboer++;
            }
        }
    }
    //**Hvis m,er enn tre naboceller død, 2 eller 3 levende vil den leve  */
        
    public void oppdaterStatus(){ 

            if (levende) {
            if (antLevendeNaboer > 3) {
                settDød();
            }
        } else {
            if (antLevendeNaboer == 3 || antLevendeNaboer == 2) {
                settLevende();
            }
        }
    }
 }


