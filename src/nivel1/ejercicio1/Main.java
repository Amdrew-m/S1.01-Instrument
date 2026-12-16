package nivel1.ejercicio1;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Instrument> instruments = new ArrayList<>();

        Instrument flute = new WindInstrument("Flauta",18.10);
        Instrument trumpet = new WindInstrument("Trompeta", 24.23 );
        Instrument guitar = new StringInstrument("Guitarra",25.10);
        Instrument handPan = new PercussionInstrument("Hand Pan",30.00);

        instruments.add(flute);
        instruments.add(trumpet);
        instruments.add(guitar);
        instruments.add(handPan);

        for (Instrument instrument : instruments ){
            instrument.play();
        }









    }
}