public class GameOfLife {
    //*definerer 8 rad og 12 kol tegner først verden med 0 også gjennom i=1  
    // og for i opptil rad=8 og kol=12*/
    public static void main(String[] args) {
        
        Verden verden = new Verden(8, 12);
        
        
        verden.tegn();
        
        
        for (int i = 1;i<=3; i++) {
            verden.oppdatering();
            verden.tegn();
        }
    }
}


