package nivel1.ejercicio1;

public class PercussionInstrument extends Instrument {

    public PercussionInstrument(String name, double price){
        super(name,price);
    }

    @Override
    public void play() {
        System.out.println("Esta sonando " +  getName());
    }
}
