
public class Main {
    public static void main(String[] args) {

        //System.out.println("\n=== 1. ACCESO STATIC ===");
        //Instrument.showMessage();


                    //se ejecuta cada vez que se crea un objeto
        System.out.println("\n=== 2. CREACION DE INTRUMENTOS===");
        Instrument windInstrument = new WindInstrument("Flauta",18.10);
        Instrument stringInstrument = new StringInstrument("Guitarra",18.10);
        Instrument percussionInstrument = new PercussionInstrument("Hand Pan",22.00);

        System.out.println("\n==3. POLIMORFISMO ===");
        windInstrument.play();
        stringInstrument.play();
        percussionInstrument.play();

    }
}